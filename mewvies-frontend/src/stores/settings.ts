import settingsService from '@/services/settings-service'
import { useStorage, watchDebounced } from '@vueuse/core'
import { defineStore } from 'pinia'
import type { WatchHandle } from 'vue'

const html = document.querySelector('html')!
const body = document.body

export const useSettingsStore = defineStore('settings', () => {
	const settings = useStorage<Settings>('mewvies.settings', {
		tmdbKey: '',
		colorMode: 'auto'
	})

	function setColorMode(mode: SettingsColorMode) {
		html.classList.remove('mew-prefers-light-mode', 'mew-prefers-dark-mode')
		delete body.dataset['theme']
		if (mode !== 'auto') {
			html.classList.add(`mew-prefers-${mode}-mode`)
			body.dataset['theme'] = mode
		}
	}

	setColorMode(settings.value.colorMode)
	watch(() => settings.value.colorMode, setColorMode)

	let autoSaveHandle: WatchHandle | undefined = undefined
	async function load() {
		settings.value = await settingsService.getSettings()

		if (autoSaveHandle) {
			autoSaveHandle.stop()
		}

		// Only set up the watch after the DB settings have been loaded
		autoSaveHandle = watchDebounced(settings, save, {deep: true, debounce: 500})
	}

	async function save() {
		await settingsService.save(settings.value)
	}

	void load()

	return { settings, load }
})
