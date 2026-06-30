import movieService from '@/services/movie-service'
import { defineStore } from 'pinia'

export const useMovieStore = defineStore('movies', () => {
	const movieList = ref([] as Movie[])

	async function loadMovies() {
		movieList.value = await movieService.findAll()
	}

	const indexedMovies = computed(() =>
		movieList.value.reduce((o: Record<number, Movie>, movie) => {
			o[movie.id] = movie
			return o
		}, {})
	)

	loadMovies()

	return { movieList, indexedMovies }
})
