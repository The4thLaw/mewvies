import mergedMessages from '@intlify/unplugin-vue-i18n/messages'
import { config } from "@vue/test-utils"
import buefy from 'buefy'
import { vi } from 'vitest'
import { createI18n } from 'vue-i18n'

// Use the actual i18n messages in component tests
const i18n = createI18n({
	locale: 'en',
	messages: mergedMessages
})


config.global.plugins = [
	buefy, i18n
]

vi.mock('@unhead/vue', () => ({
	useHead: vi.fn()
}))

localStorage.setItem('mewvies.watcher', JSON.stringify({
	id: 42,
	name: 'Me',
	avatar: 'foo:bar',
	colorMode: 'auto'
} satisfies Watcher))
