import { defineStore } from 'pinia'

export const useUiStore = defineStore('ui', () => {
	const loading = ref(false)

	return { loading }
})
