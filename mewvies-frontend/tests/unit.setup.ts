import { config } from "@vue/test-utils"
import { vi } from 'vitest'

const tMock = (tKey: string, args: Record<string, any>) => JSON.stringify({
	key: tKey,
	...args
})

vi.mock('vue-i18n', () => {
	return {
		useI18n: () => ({
			t: tMock
		})
	}
})

import buefy from 'buefy'
config.global.mocks = {
	$t: tMock
}
config.global.plugins = [
	buefy
]

vi.mock('@unhead/vue', () => ({
	useHead: vi.fn()
}))

localStorage.setItem('mewvies.watcher', JSON.stringify({
	id: 42,
	name: 'Me',
	avatar: 'foo:bar'
} satisfies Watcher))
