import Vue from 'vue'
import Vuex from 'vuex'
import axios from 'axios'

Vue.use(Vuex)

export default new Vuex.Store({
  state: {
    movies: []
  },
  mutations: {
    setMovies (state, payload) {
      state.movies = payload.movies
    }
  },
  actions: {
    loadMovies: (context) => {
      axios.get('http://localhost:3000/movies').then(response => {
        // TODO: this doesn't refresh the state in MovieIndex
        context.commit('setMovies', { movies: response })
      })
    }
  }
})
