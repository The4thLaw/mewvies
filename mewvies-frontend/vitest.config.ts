import { mergeConfig } from 'vite'
import { defineConfig } from 'vitest/config'
import viteConfig from './vite.config'

export default defineConfig(
	mergeConfig(viteConfig, {
		test: {
			setupFiles: ['tests/unit.setup.ts'],
			environment: 'jsdom',

			coverage: {
				reporter: ['lcov']
			},
		}
	})
)
