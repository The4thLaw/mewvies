import mergedMessages from '@intlify/unplugin-vue-i18n/messages'
import { createHead } from '@unhead/vue/client'
import buefy from 'buefy'
import 'buefy/dist/css/buefy.css'
import 'normalize.css'
import { createPinia } from 'pinia'
import { createApp } from 'vue'
import { createI18n } from 'vue-i18n'

import { fullscreenImagePlugin } from 'vue-3-fullscreen-image-directive-plugin'
import 'vue-3-fullscreen-image-directive-plugin/style.css'
import App from './App.vue'
import MdiIcon from './components/MdiIcon.vue'
import { locale } from './myenv'
import router from './router'

const i18n = createI18n({
	locale,
	fallbackLocale: locale === 'fr' ? 'en' : 'fr',
	messages: mergedMessages
})
document.documentElement.setAttribute('lang', locale.replaceAll('_', '-'))

const app = createApp(App)

app.component('mdi-icon', MdiIcon)

app.use(createPinia())
app.use(router)
app.use(i18n)
app.use(buefy, {
	defaultIconComponent: 'mdi-icon',
	defaultIconPack: undefined,
	defaultCompatFallthrough: false
})
app.use(createHead())
app.use(fullscreenImagePlugin)

app.mount('#app')
