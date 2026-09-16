import movieService from '@/services/movie-service'
import { defineStore } from 'pinia'
import { useUiStore } from './ui'

export const useMovieStore = defineStore('movies', () => {
	const movieList = ref([] as Movie[])
	const ui = useUiStore()

	async function loadMovies() {
		ui.loading = true
		movieList.value = await movieService.findAll()
		ui.loading = false
	}

	async function deleteMovie(movie: Movie) {
		await movieService.delete(movie)
		const index = movieList.value.indexOf(movie)
		if (index > -1) {
			movieList.value.splice(index, 1)
		}
	}

	const indexedMovies = computed(() =>
		movieList.value.reduce((o: Record<number, Movie>, movie) => {
			o[movie.id] = movie
			return o
		}, {})
	)

	loadMovies()

	return { movieList, indexedMovies, loadMovies, deleteMovie }
})
