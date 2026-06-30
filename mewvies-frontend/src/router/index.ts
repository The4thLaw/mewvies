import ImageIndex from '@/pages/ImageIndex.vue'
import MovieDetails from '@/pages/MovieDetails.vue'
import { createRouter, createWebHistory } from 'vue-router'

const router = createRouter({
	history: createWebHistory(import.meta.env.BASE_URL),
	routes: [
		{
			path: '/images',
			alias: '/',
			name: 'image-index',
			// route level code-splitting
			// this generates a separate chunk (image-index.[hash].js) for this route
			// which is lazy-loaded when the route is visited.
			// component: () => import(/* webpackChunkName: "image-index" */ './views/ImageIndex.vue')
			component: ImageIndex
		},
		{
			path: '/movies/:id/view',
			component: MovieDetails
		}
	]
})

export default router
