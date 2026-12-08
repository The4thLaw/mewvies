import movieService from '@/services/movie-service'
import { defineStore } from 'pinia'
import { useUiStore } from './ui'

export const useMovieStore = defineStore('movies', () => {
	const movieList = ref([] as Movie[])
	const ui = useUiStore()

	async function loadMovies() {
		ui.loading = true
		console.log('YYYY')
		movieList.value = await movieService.findAll()
		console.log('BBBBB')
		console.log('ZZZZ', movieList.value)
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

	void loadMovies()

	const groupings = computed(() => [
		...new Set(movieList.value.filter((m) => !!m.groupingName).map((m) => m.groupingName))
	])

	return { movieList, groupings, indexedMovies, loadMovies, deleteMovie }
})
