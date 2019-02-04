import Vue from 'vue'
import App from './App.vue'
import router from './router'
import store from './store'
import i18n from './i18n'

// FontAwesome stuff
import { library } from '@fortawesome/fontawesome-svg-core'
import { faFilm, faFont, faPlus, faEdit, faTrash, faArrowLeft, faArrowRight } from '@fortawesome/free-solid-svg-icons'
import { FontAwesomeIcon } from '@fortawesome/vue-fontawesome'
library.add(faFilm, faFont, faPlus, faEdit, faTrash, faArrowLeft, faArrowRight)
Vue.component('font-awesome-icon', FontAwesomeIcon)

Vue.config.productionTip = false

new Vue({
  router,
  store,
  i18n,
  render: h => h(App)
}).$mount('#app')
