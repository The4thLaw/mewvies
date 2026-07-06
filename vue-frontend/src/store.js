import { apiRoot } from "@/myenv"
import axios from "axios"
import Vue from "vue"
import Vuex from "vuex"

Vue.use(Vuex)

function indexMovies(state, movies) {
  // Index movies by ID
  var indexedMovies = movies.reduce(function (o, movie) {
    // console.log(movie)
    o[movie.id] = movie
    return o
  }, {})
  // console.log(JSON.stringify(movies));

  /* We have two options here:
   * - Movies was initialized to an empty array, and it is already an observable.
   *	 We can set the variable with a standard JavaScript assignment.
   * - Movies was not initialized. Since Vue cannot monitor the creation of properties,
   *	 we need a special call: Vue.set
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
    indexedMovies: {},
  },
  mutations: {
    setMovies(state, payload) {
      indexMovies(state, payload.movies)
      console.log("Set the movies")
    },

    addMovie(state, movie) {
      console.log("Adding movie")
      let currentMovies = state.movies
      let found = false
      for (let i = 0; i < currentMovies.length && !found; i++) {
        if (currentMovies[i].id === movie.id) {
          console.log("This movie is in the store, updating it")
          currentMovies[i] = movie
          found = true
        }
      }

      if (!found) {
        console.log("This movie is not in the store, adding it")
        currentMovies.push(movie)
      }

      indexMovies(state, currentMovies)
    },

    removeMovie(state, movie) {
      delete state.indexedMovies[movie.id]
      const index = state.movies.indexOf(movie)
      if (index > -1) {
        state.movies.splice(index, 1)
      }
    },
  },

  actions: {
    loadMovies: (context) => {
      // Returning the Promise after our 'then' clause allows chaining calls,
      // because we can resolve the promise only when the context is committed
      return axios.get(apiRoot + "movies").then((response) => {
        context.commit("setMovies", { movies: response.data })
      })
    },

    loadMoviesIfUnset: (context) => {
      if (context.state.movies.length > 0) {
        return undefined
      }

      // Again, returning the Promise from the dispatch allows us to chain calls
      // when the dispatch has been run.
      // Note that this works because the loadMovies action returns a Promise. See
      // https://vuex.vuejs.org/guide/actions.html
      return context.dispatch("loadMovies")
    },

    saveMovie: (context, movie) => {
      // Here we don't directly return the Promise from the 'then' clause because we
      // want to resolve it with a specific parameter: the ID of the saved movie
      return new Promise((resolve, reject) => {
        if (movie.id) {
          return axios
            .put(apiRoot + "movies/" + movie.id, movie)
            .then((response) => {
              context.commit("addMovie", response.data)
              resolve(movie.id)
            })
            .catch(reject)
        }
        return axios
          .post(apiRoot + "movies/", movie)
          .then((response) => {
            context.commit("addMovie", response.data)
            resolve(response.data.id)
          })
          .catch(reject)
      })
    },

    deleteMovie: (context, movie) => {
      // Once again, we return the promise from after our then clause to allow chaining only
      // when the context is committed
      return axios.delete(apiRoot + "movies/" + movie.id).then((response) => {
        context.commit("removeMovie", movie)
      })
    },
  },
})
