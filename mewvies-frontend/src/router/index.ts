import MovieIndex from '@/components/MovieIndex.vue'
import PlainLayout from '@/layouts/PlainLayout.vue'
import ManagePage from '@/pages/ManagePage.vue'
import MovieDetails from '@/pages/MovieDetails.vue'
import MovieEdit from '@/pages/MovieEdit.vue'
import WatcherEdit from '@/pages/WatcherEdit.vue'
import WatcherList from '@/pages/WatcherList.vue'
import { createRouter, createWebHistory } from 'vue-router'

const router = createRouter({
	history: createWebHistory(import.meta.env.BASE_URL),

	scrollBehavior(_to, _from, savedPosition) {
		const mainElement = document.querySelector('#main')
		if (mainElement) {
			mainElement.scrollTo({top: 0})
		}
		if (savedPosition) {
			return savedPosition
		} else {
			return { top: 0 }
		}
	},

	routes: [
		{
			path: '/images',
			alias: ['/', '/index.html'],
			name: 'image-index',
			// route level code-splitting
			// this generates a separate chunk (image-index.[hash].js) for this route
			// which is lazy-loaded when the route is visited.
			// component: () => import(/* webpackChunkName: "image-index" */ './views/ImageIndex.vue')
			component: MovieIndex,
			props: {
				type: 'image'
			}
		},
		{
			path: '/text',
			alias: '/',
			name: 'text-index',
			// route level code-splitting
			// this generates a separate chunk (image-index.[hash].js) for this route
			// which is lazy-loaded when the route is visited.
			// component: () => import(/* webpackChunkName: "image-index" */ './views/ImageIndex.vue')
			component: MovieIndex,
			props: {
				type: 'text'
			}
		},
		{
			path: '/movies/:id/view',
			component: MovieDetails
		},
		{
			path: '/movies/new',
			component: MovieEdit
		},
		{
			path: '/movies/:id/edit',
			component: MovieEdit
		},

		{
			path: '/login',
			component: WatcherList,
			meta: {
				layout: PlainLayout
			}
		},
		{
			path: '/watchers/new',
			component: WatcherEdit,
			meta: {
				layout: PlainLayout
			}
		},
		{
			path: '/watchers/:id/edit',
			component: WatcherEdit,
			meta: {
				layout: PlainLayout
			}
		},

		{
			path: '/manage',
			component: ManagePage
		}
	]
})

router.beforeEach((to) => {
	if (to.path === '/login' || /^\/watchers\/.*/.test(to.path)) {
		return undefined
	}

	const watcher = localStorage.getItem('mewvies.watcher')
	if (!watcher) {
		console.debug('No watcher selected, redirecting to the login page')
		return '/login'
	}

	return undefined
})

export default router
