import { fileURLToPath, URL } from 'node:url'

import vueI18nPlugin from '@intlify/unplugin-vue-i18n/vite'
import vue from '@vitejs/plugin-vue'
import path from 'node:path'
import autoImport from 'unplugin-auto-import/vite'
import autoComponents from 'unplugin-vue-components/vite'
import { defineConfig } from 'vite'
import vueDevTools from 'vite-plugin-vue-devtools'

// https://vite.dev/config/
export default defineConfig({
	server: {
		proxy: {
			'/api/': 'http://localhost:16073/',
			'/images': 'http://localhost:16073/'
		}
	},
	plugins: [
		vue(),
		vueDevTools(),
		autoComponents({
			dirs: ['src/components', 'src/pages']
		}),
		autoImport({
			imports: [
				// Presets
				'vue'
			]
		}),
		vueI18nPlugin({
			include: [path.resolve(import.meta.dirname, './src/locales/**')]
		})
	],
	resolve: {
		alias: {
			'@': fileURLToPath(new URL('./src', import.meta.url))
		}
	}
})
