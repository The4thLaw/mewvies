import { useDebounceFn } from '@vueuse/core'
import { defineStore } from 'pinia'
import { useMovieStore } from './movies'
import { useWatcherStore } from './watcher'

// Inspired by vueUse but working on objects
function refDebouncedDeep<T>(value: Ref<T>, ms: MaybeRefOrGetter<number> = 300): Ref<T> {
	const debounced = ref(JSON.parse(JSON.stringify(toValue(value)))) as Ref<T>

	const updater = useDebounceFn(() => {
		debounced.value = JSON.parse(JSON.stringify(toValue(value)))
	}, ms)

	watch(value, updater, { deep: true })

	return shallowReadonly(debounced)
}

const DEFAULT_FILTERS: Filters = {
	title: '',
	groupingName: '',
	minDuration: undefined,
	maxDuration: undefined,
	minYear: undefined,
	maxYear: undefined,
	subtitled: false,
	notViewed: false,
	favourite: false,
	mediumBD: true,
	mediumDVD: true,
	mediumDVDRip: false,
	mediumFile: false,
	movieType: ''
}

function getDefaultFilters() {
	return structuredClone(DEFAULT_FILTERS)
}

export const useMovieFilters = defineStore('filters', () => {
	const movieStore = useMovieStore()
	const watcherStore = useWatcherStore()

	const filters = ref<Filters>(getDefaultFilters())

	const resetFilters = () => {
		const defaults = getDefaultFilters()
		if (JSON.stringify(defaults) !== JSON.stringify(filters.value)) {
			// Avoid triggering change events if we don't have an actual change
			filters.value = getDefaultFilters()
		}
	}

	const deferredFilters = refDebouncedDeep(filters)

	const availableMedia = computed(() => {
		const media = []
		if (deferredFilters.value.mediumBD) {
			media.push('Blu-Ray')
		}
		if (deferredFilters.value.mediumDVD) {
			media.push('DVD')
		}
		if (deferredFilters.value.mediumDVDRip) {
			media.push('DVD Rip')
		}
		if (deferredFilters.value.mediumFile) {
			media.push('AVI')
		}
		return media
	})

	const availableTypes = computed(() => {
		const types = []
		if (deferredFilters.value.movieType === '' || deferredFilters.value.movieType === 'MOVIE') {
			types.push('MOVIE')
		}
		if (deferredFilters.value.movieType === '' || deferredFilters.value.movieType === 'TV') {
			types.push('TV')
		}
		return types
	})

	const filteredMovieList = computed(() => {
		const filtered = movieStore.movieList.filter((movie: Movie) => {
			const f = deferredFilters.value
			if (
				f.title &&
				!(
					(movie.localTitle && movie.localTitle.toLocaleLowerCase().includes(f.title.toLocaleLowerCase())) ||
					(movie.originalTitle && movie.originalTitle.toLocaleLowerCase().includes(f.title.toLocaleLowerCase()))
				)
			) {
				return false
			}
			if (f.groupingName && movie.groupingName !== f.groupingName) {
				return false
			}
			if (f.minDuration && f.minDuration > movie.duration) {
				return false
			}
			if (f.maxDuration && f.maxDuration < movie.duration) {
				return false
			}
			if (f.minYear && f.minYear > movie.year) {
				return false
			}
			if (f.maxYear && f.maxYear < movie.year) {
				return false
			}
			if (f.subtitled && !movie.subtitled) {
				return false
			}
			if (f.notViewed && !watcherStore.isInWatchListOfCurrentWatcher(movie)) {
				return false
			}
			if (f.favourite && !watcherStore.isFavouriteOfCurrentWatcher(movie)) {
				return false
			}
			if (!availableMedia.value.includes(movie.medium)) {
				return false
			}
			if (!availableTypes.value.includes(movie.type)) {
				return false
			}
			return true
		})

		// Doubly-link the list. Note that this corrupts the main movie list but it's not a problem
		if (filtered.length == 1) {
			filtered[0]!.next = undefined
			filtered[0]!.previous = undefined
		} else if (filtered.length > 1) {
			let prev = filtered[0]!
			prev.previous = undefined
			for (let i = 1; i < filtered.length; i++) {
				prev.next = filtered[i]
				filtered[i]!.previous = prev
				prev = filtered[i]!
			}
			filtered[filtered.length - 1]!.next = undefined
		}

		return filtered
	})

	return {
		filters,
		filteredMovieList,
		resetFilters
	}
})
