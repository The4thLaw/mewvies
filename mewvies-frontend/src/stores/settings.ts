import { defineStore } from 'pinia'

type SettingsUiMode = 'auto' | 'light' | 'dark'

interface Settings {
	uiMode: SettingsUiMode
}

const html = document.querySelector('html')!
const body = document.body

export const useSettingsStore = defineStore('settings', () => {
	const settings = ref<Settings>({
		uiMode: 'dark'
	})

	function setUiMode(mode: SettingsUiMode) {
		html.classList.remove('mew-prefers-light-mode', 'mew-prefers-dark-mode')
		delete body.dataset['theme']
		if (mode !== 'auto') {
			html.classList.add(`mew-prefers-${mode}-mode`)
			body.dataset['theme'] = mode
		}
	}

	setUiMode(settings.value.uiMode)
	watch(() => settings.value.uiMode, setUiMode)

	// TODO: store a copy in the local storage and restore it before contacting the server

	return { settings }
})
