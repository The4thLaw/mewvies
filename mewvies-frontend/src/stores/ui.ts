import { defineStore } from 'pinia'

export const useUiStore = defineStore('ui', () => {
	const loading = ref(false)

	async function withLoading(callback: () => Promise<void>) {
		loading.value = true
		await callback()
		loading.value = false
	}

	return { loading, withLoading }
})
