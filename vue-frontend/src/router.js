import Vue from 'vue'
import Router from 'vue-router'
import ImageIndex from '@/views/ImageIndex'
import MovieDetails from '@/views/MovieDetails'
import MovieEdit from '@/views/MovieEdit'
import TextIndex from '@/views/TextIndex'

Vue.use(Router)

export default new Router({
  mode: 'history',
  base: process.env.BASE_URL,
  routes: [
    {
      path: '/text',
      name: 'text-index',
      component: TextIndex
    },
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
      path: '/movies/new',
      component: MovieEdit
    },
    {
      path: '/movies/:id/view',
      component: MovieDetails
    },
    {
      path: '/movies/:id/edit',
      component: MovieEdit
    }
  ]
})
