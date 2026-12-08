import { vi } from 'vitest'

const tMock = (tKey: string, args: Record<string, any>) => ({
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

config.global.mocks = {
	$t: tMock
}

localStorage.setItem('mewvies.watcher', JSON.stringify({
	id: 42,
	name: 'Me',
	avatar: 'foo:bar'
} satisfies Watcher))

// tests/unit.setup.ts
import { config } from "@vue/test-utils"

