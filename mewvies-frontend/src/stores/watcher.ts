import watcherService from '@/services/watcher-service'
import { defineStore } from 'pinia'
import { useRouter } from 'vue-router'

export const useWatcherStore = defineStore('watcher', () => {
	const router = useRouter()

	const watcher = ref({} as Watcher)

	const fromLocalStorage = JSON.parse(localStorage.getItem('mewvies.watcher') ?? '{}')
	if (!fromLocalStorage?.id) {
		// Safeguard but should never happen
		router.push('/login')
	}
	watcher.value = fromLocalStorage as Watcher

	async function revalidate() {
		try {
			const loaded = await watcherService.findById(watcher.value.id)
			watcher.value = loaded
		} catch (e: any) {
			console.warn('Watcher from local storage is no longer valid, requesting new selection')
			router.push('/login')
		}
	}

	function selectWatcher(w: Watcher) {
		watcher.value = w
		localStorage.setItem('mewvies.watcher', JSON.stringify(w))
		revalidate()
	}

	return { watcher, revalidate, selectWatcher }
})
