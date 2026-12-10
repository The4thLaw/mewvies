import { vi } from 'vitest'

vi.mock('@/services/settings-service', () => {
	return {
		default: {
			async getSettings(): Promise<Settings> {
				return Promise.resolve({
					tmdbKey: '',
					colorMode: 'auto'
				})
			},

			async save(settings: Settings): Promise<Settings> {
				return Promise.resolve(settings)
			}
		}
	}
})
