import watcherService from '@/services/watcher-service'
import { defineStore } from 'pinia'
import { useRouter } from 'vue-router'
import { useMovieFilters } from './filters'
import { useUiStore } from './ui'

type ParsedWatcherList = Record<number, Set<number>>

const html = document.querySelector('html')!
const body = document.body
function setColorMode(mode: SettingsColorMode) {
	html.classList.remove('mew-prefers-light-mode', 'mew-prefers-dark-mode')
	delete body.dataset['theme']
	if (mode !== 'auto') {
		html.classList.add(`mew-prefers-${mode}-mode`)
		body.dataset['theme'] = mode
	}
}

export const useWatcherStore = defineStore('watcher', () => {
	const router = useRouter()
	const ui = useUiStore()
	const filters = useMovieFilters()

	const watcher = ref({} as Watcher)
	const watchers = ref<Watcher[]>([])
	const favourites = ref<ParsedWatcherList>({})
	const watchList = ref<ParsedWatcherList>({})

	const colorMode = computed(() => watcher.value.colorMode ?? 'auto')
	setColorMode(colorMode.value)
	watch(() => watcher.value.colorMode, (newCM: SettingsColorMode) => {
		setColorMode(newCM)
		localStorage.setItem('mewvies.watcher', JSON.stringify(watcher.value))
		watcherService.save(watcher.value)
	})

	const fromLocalStorage = JSON.parse(localStorage.getItem('mewvies.watcher') ?? '{}')
	if (!fromLocalStorage?.id) {
		// Safeguard but should never happen
		void router.push('/login')
	}
	watcher.value = fromLocalStorage as Watcher

	async function revalidate() {
		if (!watcher.value.id) {
			console.warn('Watcher from local storage is no longer valid (no ID), requesting new selection')
			await router.push('/login')
			return
		}
		try {
			const loaded = await watcherService.findById(watcher.value.id)
			watcher.value = loaded
			await loadWatchers()
		} catch (e) {
			console.warn('Watcher from local storage is no longer valid, requesting new selection')
			console.debug('Error was', e)
			await router.push('/login')
		}
	}

	async function selectWatcher(w: Watcher) {
		watcher.value = w
		localStorage.setItem('mewvies.watcher', JSON.stringify(w))
		await revalidate()
		filters.resetFilters()
	}

	async function loadWatchers() {
		watchers.value = await watcherService.findAll()
		favourites.value = toParsedWatcherList(await watcherService.loadFavourites())
		watchList.value = toParsedWatcherList(await watcherService.loadWatchList())
	}

	function toParsedWatcherList(wl: WatcherList): ParsedWatcherList {
		const ret: ParsedWatcherList = {}
		for (const w in wl) {
			if (wl[w]?.length) {
				ret[w] = new Set(wl[w])
			}
		}
		return ret
	}

	function addToFavourites(m: Movie): Promise<void> {
		return ui.withLoading(async () => {
			await watcherService.addToFavourites(watcher.value, m)
			addTo(favourites, m)
		})
	}

	async function addToWatchList(m: Movie): Promise<void> {
		return ui.withLoading(async () => {
			await watcherService.addToWatchList(watcher.value, m)
			addTo(watchList, m)
		})
	}

	function addTo(list: Ref<ParsedWatcherList>, m: Movie) {
		list.value[watcher.value.id] ??= new Set()
		list.value[watcher.value.id]!.add(m.id)
	}

	async function removeFromFavourites(m: Movie): Promise<void> {
		return ui.withLoading(async () => {
			await watcherService.removeFromFavourites(watcher.value, m)
			removeFrom(favourites, m)
		})
	}

	async function removeFromWatchList(m: Movie): Promise<void> {
		return ui.withLoading(async () => {
			await watcherService.removeFromWatchList(watcher.value, m)
			removeFrom(watchList, m)
		})
	}

	function removeFrom(list: Ref<ParsedWatcherList>, m: Movie) {
		list.value[watcher.value.id]?.delete(m.id)
	}

	function isFavouriteOfCurrentWatcher(m: Movie): boolean {
		return isInList(favourites, m)
	}

	function isInWatchListOfCurrentWatcher(m: Movie): boolean {
		return isInList(watchList, m)
	}

	function isInList(list: Ref<ParsedWatcherList>, m: Movie, w: Watcher = watcher.value): boolean {
		return list.value[w.id]?.has(m.id) ?? false
	}

	function watchersWhoFavourited(m: Movie) {
		const ret: Watcher[] = []
		for (const w of watchers.value) {
			if (isInList(favourites, m, w)) {
				ret.push(w)
			}
		}
		return ret.sort((w1, w2) => w1.name.localeCompare(w2.name))
	}

	return {
		watcher, watchers, revalidate, selectWatcher, colorMode,
		addToFavourites, removeFromFavourites, isFavouriteOfCurrentWatcher,
		addToWatchList, removeFromWatchList, isInWatchListOfCurrentWatcher,
		favourites, watchList,
		watchersWhoFavourited
	 }
})
