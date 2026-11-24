import { fileURLToPath, URL } from 'node:url'

import vueI18nPlugin from '@intlify/unplugin-vue-i18n/vite'
import vue from '@vitejs/plugin-vue'
import path from 'node:path'
import autoImport from 'unplugin-auto-import/vite'
import autoComponents from 'unplugin-vue-components/vite'
import { defineConfig } from 'vite'
import { VitePWA } from 'vite-plugin-pwa'
import vueDevTools from 'vite-plugin-vue-devtools'
import svgLoader from 'vite-svg-loader'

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
		svgLoader({
			svgoConfig: {
				multipass: true,
				plugins: [
					{
						name: 'preset-default',
						params: {
							overrides: {
								// Keeps the reel group when optimizing
								cleanupIds: false,
							}
						}
					}
				]
			}
		}),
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
		}),
		VitePWA({
			devOptions: {
				enabled: true
			},
			includeAssets: ['favicon.*', '*.png', '*.svg', '*.ttf'],
			manifest: {
				id: 'org.the4thlaw.mewvies',
				name: 'Mewvies',
				short_name: 'Mewvies',
				description: 'Gestionnaire de collection de films',
				theme_color: '#dddddd',
				background_color: '#000000',
				display: 'standalone',
				display_override: ['fullscreen', 'minimal-ui'],
				lang: 'fr',
				orientation: 'any',
				screenshots: [
					{
						src: 'screenshot-desktop-1.png',
						sizes: '1789x977',
						form_factor: 'wide',
						type: 'image/png'
					}
				],
				icons: [
					{
						src: 'pwa-192x192.png',
						sizes: '192x192',
						type: 'image/png',
						purpose: 'any'
					},
					{
						src: 'pwa-512x512.png',
						sizes: '512x512',
						type: 'image/png',
						purpose: 'any'
					},
					{
						src: 'pwa-maskable-192x192.png',
						sizes: '192x192',
						type: 'image/png',
						purpose: 'maskable'
					},
					{
						src: 'pwa-maskable-512x512.png',
						sizes: '512x512',
						type: 'image/png',
						purpose: 'maskable'
					}
				]
			},
			workbox: {
				runtimeCaching: [
					{
						urlPattern: /^https:\/\/api\.themoviedb\.org\/\d+\/movie\/\d+.*/i,
						handler: 'StaleWhileRevalidate',
						options: {
							cacheName: 'tmdb-cache',
							expiration: {
								maxEntries: 400,
								maxAgeSeconds: 60 * 60 * 24 * 7 // <== 7 days
							},
							cacheableResponse: {
								statuses: [0, 200]
							}
						}
					},
					{
						urlPattern: /^\/images\/(covers|backdrops)\/.*/i,
						handler: 'CacheFirst',
						options: {
							cacheName: 'image-cache',
							expiration: {
								maxEntries: 10000,
								maxAgeSeconds: 60 * 60 * 24 * 60 // <== 60 days
							},
							cacheableResponse: {
								statuses: [0, 200]
							}
						}
					}
				]
			}
		})
	],
	resolve: {
		alias: {
			'@': fileURLToPath(new URL('./src', import.meta.url))
		}
	}
})
