import Vue from 'vue'
import Vuex from 'vuex'
import axios from 'axios'

Vue.use(Vuex)

export default new Vuex.Store({
  state: {
    movies: [],
    indexedMovies: {}
  },
  mutations: {
    setMovies (state, payload) {
      // Index movies by ID
      var indexedMovies = payload.movies.reduce(function (o, movie) {
        console.log(movie)
        o[movie.id] = movie
        return o
      }, {})
      // console.log(JSON.stringify(movies));

      /* We have two options here:
       * - Movies was initialized to an empty array, and it is already an observable.
       *   We can set the variable with a standard JavaScript assignment.
       * - Movies was not initialized. Since Vue cannot monitor the creation of properties,
       *   we need a special call: Vue.set
       *
       * In both cases, mapState will take care of updating the data in the components, meaning
       * that we don't need special code in them to adapt to changes in the store.
       *
       * References:
       * - https://vuejs.org/v2/api/#Vue-set
       * - https://vuejs.org/v2/guide/reactivity.html
       * - https://stackoverflow.com/a/40828211/109813
       * - https://stackoverflow.com/a/49122742/109813
       */
      state.movies = payload.movies
      state.indexedMovies = indexedMovies
      // Vue.set(state, 'movies', payload.movies)
    }
  },
  actions: {
    loadMovies: (context) => {
      axios.get('http://localhost:3000/movies').then(response => {
        // TODO: this doesn't refresh the state in MovieIndex
        context.commit('setMovies', { movies: response.data })
      })
    }
  }
})
