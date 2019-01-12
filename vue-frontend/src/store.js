import Vue from 'vue'
import Vuex from 'vuex'
import axios from 'axios'

Vue.use(Vuex)

function indexMovies (state, movies) {
  // Index movies by ID
  var indexedMovies = movies.reduce(function (o, movie) {
    // console.log(movie)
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
  state.movies = movies
  state.indexedMovies = indexedMovies
}

export default new Vuex.Store({
  state: {
    movies: [],
    indexedMovies: {}
  },
  mutations: {
    setMovies (state, payload) {
      indexMovies(state, payload.movies)
      console.log('Set the movies')
    },

    addMovie (state, movie) {
      console.log('Adding movie')
      let currentMovies = state.movies
      let found = false
      for (let i = 0; i < currentMovies.length && !found; i++) {
        if (currentMovies[i].id === movie.id) {
          console.log('This movie is in the store, updating it')
          currentMovies[i] = movie
          found = true
        }
      }

      if (!found) {
        console.log('This movies is not in the store, adding it')
        currentMovies.push(movie)
      }

      indexMovies(state, currentMovies)
    },

    removeMovie (state, movie) {
      delete state.indexedMovies[movie.id]
      const index = state.movies.indexOf(movie)
      if (index > -1) {
        state.movies.splice(index, 1)
      }
    }
  },

  actions: {
    loadMovies: (context) => {
      // We could just make the axios calls. However, returning a Promise allows chaning calls,
      // because we can resolve the promise only when the axios call is done
      return new Promise((resolve, reject) => {
        axios.get(process.env.VUE_APP_API_FALLBACK_ENDPOINT + 'movies').then(response => {
          context.commit('setMovies', { movies: response.data })
          resolve()
        })
      })
    },

    loadMoviesIfUnset: (context) => {
      if (context.state.movies.length > 0) {
        return
      }

      // Again, returning a Promise allows us to chain calls when the dispatch has been run
      return new Promise((resolve, reject) => {
        context.dispatch('loadMovies').then(() => {
          resolve()
        })
      })
    },

    saveMovie: (context, movie) => {
      return new Promise((resolve, reject) => {
        if (movie.id) {
          return axios.put(process.env.VUE_APP_API_FALLBACK_ENDPOINT + 'movies/' + movie.id, movie).then(response => {
            context.commit('addMovie', response.data)
            resolve(movie.id)
          })
        } else {
          axios.post(process.env.VUE_APP_API_FALLBACK_ENDPOINT + 'movies/', movie).then(response => {
            context.commit('addMovie', response.data)
            resolve(response.data.id)
          })
        }
      })
    },

    deleteMovie: (context, movie) => {
      return new Promise((resolve, reject) => {
        return axios.delete(process.env.VUE_APP_API_FALLBACK_ENDPOINT + 'movies/' + movie.id).then(response => {
          context.commit('removeMovie', movie)
          resolve()
        }).catch(reject)
      })
    }
  }
})
