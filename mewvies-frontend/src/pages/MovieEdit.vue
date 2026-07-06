<template>
	<div class="v-MovieEdit">
		<form @submit.prevent="saveMovie">
			<div id="v-MovieEdit__typeField" class="v-MovieEdit__field">
				<label>{{ $t('field.movie.type') }}</label>
				<div class="v-MovieEdit__input">
					<label>
						<input v-model="movie.type" type="radio" value="MOVIE">
						{{ $t('field.movie.type.movie') }}
					</label>
					<label>
						<input v-model="movie.type" type="radio" value="TV">
						{{ $t('field.movie.type.tv') }}
					</label>
				</div>
			</div>

			<div class="v-MovieEdit__field">
				<label>{{ $t('actions.searchTMDB') }}</label>
				<div class="v-MovieEdit__input">
					<input v-model="searchInput" id="searchInput" @input="searchTMDB">
				</div>
				<ul v-if="tmdbSearchResults?.length" class="v-MovieEdit__searchResults">
					<template v-if="movie.type === 'MOVIE'">
						<li v-for="searchResult in movieResults" :key="searchResult.id"
								@click="selectMovie(searchResult.id)">
							<span class="v-MovieEdit__resultTitle">
								{{ searchResult.title }}
							</span>
							<span v-if="searchResult.title !== searchResult.original_title"
								class="v-MovieEdit__resultOrigTitle">
								{{ searchResult.original_title }}
							</span>
							<span v-if="searchResult.release_date" class="v-MovieEdit__resultYear">
								({{ searchResult.release_date.substring(0, 4) }})
							</span>
							<img v-if="searchResult.poster_path"
								:src="`https://image.tmdb.org/t/p/w154/${searchResult.poster_path}`">
						</li>
					</template>
					<template v-else>
						<li v-for="searchResult in tvResults" :key="searchResult.id"
								@click="selectMovie(searchResult.id)">
							<template v-if="movie.type === 'TV'">
								<span class="v-MovieEdit__resultTitle">
									{{ searchResult.name }}
								</span>
								<span v-if="searchResult.first_air_date" class="v-MovieEdit__resultYear">
									({{ searchResult.first_air_date.substring(0, 4) }})
								</span>
								<img v-if="searchResult.poster_path"
									:src="`https://image.tmdb.org/t/p/w154/${searchResult.poster_path}`">
							</template>
						</li>
					</template>
				</ul>
			</div>
			<div class="v-MovieEdit__field">
				<label>{{ $t('field.movie.localTitle') }}</label>
				<div class="v-MovieEdit__input">
					<input v-model="movie.localTitle" required>
				</div>
			</div>

			<div class="v-MovieEdit__field">
				<label>{{ $t('field.movie.originalTitle') }}</label>
				<div class="v-MovieEdit__input">
					<input v-model="movie.originalTitle" required>
				</div>
			</div>

			<div v-if="movie.type === 'MOVIE'" class="v-MovieEdit__field">
				<label>{{ $t('field.movie.duration.edit') }}</label>
				<div class="v-MovieEdit__input">
					<input v-model="movie.duration" type="number">
				</div>
			</div>

			<div class="v-MovieEdit__field">
				<label>{{ $t('field.movie.year') }}</label>
				<div class="v-MovieEdit__input">
					<input v-model="movie.year" type="number">
				</div>
			</div>

			<div class="v-MovieEdit__field">
				<label>{{ $t('field.movie.medium') }}</label>
				<div class="v-MovieEdit__input">
					<select v-model="movie.medium" required>
						<option value="Blu-Ray">Blu-Ray</option>
						<option value="DVD">DVD</option>
						<option value="DVD Rip">DVD Rip</option>
						<option value="AVI">AVI</option>
					</select>
				</div>
			</div>

			<div class="v-MovieEdit__field">
				<label>{{ $t('field.movie.versions') }}</label>
				<div class="v-MovieEdit__input">
					<ul>
						<li><label><input v-model="movie.originalVersion" type="checkbox">
								{{ $t('field.movie.versions.value.original') }}
							</label></li>
						<li><label><input v-model="movie.translated" type="checkbox">
								{{ $t('field.movie.versions.value.translated') }}
							</label></li>
						<li><label><input v-model="movie.subtitled" type="checkbox">
								{{ $t('field.movie.versions.value.subtitled') }}
							</label></li>
					</ul>
				</div>
			</div>

			<div class="v-MovieEdit__field">
				<div class="v-MovieEdit__input">
					<label><input v-model="movie.viewed" type="checkbox">
						{{ $t('field.movie.viewed') }}
					</label>
				</div>
			</div>

			<div class="v-MovieEdit__field">
				<label>{{ $t('field.movie.comment') }}</label>
				<div class="v-MovieEdit__input">
					<input v-model="movie.comment">
				</div>
			</div>

			<div class="v-MovieEdit__field">
				<label>{{ $t('field.movie.loanedTo') }}</label>
				<div class="v-MovieEdit__input">
					<input v-model="movie.loanedTo">
				</div>
			</div>

			<div class="v-MovieEdit__field">
				<label>{{ $t('field.movie.loanDate') }}</label>
				<div class="v-MovieEdit__input">
					<input v-model="movie.loanDate" type="date">
				</div>
			</div>

			<input :value="$t('button.movie.save')" type="submit">
		</form>
	</div>
</template>

<script setup lang="ts">
import movieService from '@/services/movie-service'
import tmdb from '@/services/tmdb'
import { useMovieStore } from '@/stores/movies'
import type { MovieDetails, MovieResultItem, TVSeriesDetails, TVSeriesResultItem } from '@lorenzopant/tmdb'
import { useHead } from '@unhead/vue'
import debounce from 'lodash.debounce'
import { useI18n } from 'vue-i18n'
import { useRoute, useRouter } from 'vue-router'

const { t } = useI18n()
const route = useRoute()
const router = useRouter()
const movieStore = useMovieStore()

const DEFAULT_MOVIE: Partial<Movie> = {
	type: 'MOVIE',
	medium: 'Blu-Ray',
	originalVersion: true,
	translated: true,
	subtitled: true
}
const getDefaultMovie = () => JSON.parse(JSON.stringify(DEFAULT_MOVIE)) as Partial<Movie>

const movie = ref<Partial<Movie>>(getDefaultMovie())
const searchInput = ref('')

const tmdbSearchResults = ref<MovieResultItem[] | TVSeriesResultItem[] | undefined>(undefined)
const movieResults = computed(() => tmdbSearchResults.value as MovieResultItem[])
const tvResults = computed(() => tmdbSearchResults.value as TVSeriesResultItem[])

useHead({
	title: () => movie.value.id ? movie.value.localTitle : t('nav.top.add')
})

async function loadData() {
	movie.value = getDefaultMovie()

	const id = parseInt(route.params.id as string, 10)
	if (id) {
		const loaded = await movieService.findById(id)
		if (!loaded) {
			console.warn('Could not find movie with id', id)
			return
		}
		movie.value = loaded
	}
}

loadData()
watch(route, loadData)

const searchTMDB = debounce(async (e) => {
	if (!e.target.value || e.target.value.length <= 3) {
		console.log('Value too short to search for')
		tmdbSearchResults.value = undefined
		return
	}

	// See supported sizes on https://developer.themoviedb.org/reference/configuration-details
	if (movie.value.type === 'MOVIE') {
		tmdbSearchResults.value = (await tmdb.search.movies({query: e.target.value})).results
	} else {
		tmdbSearchResults.value = (await tmdb.search.tv_series({query: e.target.value})).results
	}
}, 500)

async function selectMovie(tmdbId: number) {
	let tmdbData: MovieDetails | TVSeriesDetails
	// Re-fetch detailed data
	if (movie.value.type === 'MOVIE') {
		tmdbData = await tmdb.movies.details({ movie_id: tmdbId })
		movie.value.localTitle = tmdbData.title
		movie.value.originalTitle = tmdbData.original_title
		movie.value.duration = tmdbData.runtime
		movie.value.year = parseInt(tmdbData.release_date.substring(0, 4))
	} else {
		tmdbData = await tmdb.tv_series.details({ series_id: tmdbId })
		movie.value.localTitle = tmdbData.name
		movie.value.originalTitle = tmdbData.original_name
		movie.value.year = parseInt(tmdbData.first_air_date.substring(0, 4))
	}

	movie.value.tmdbID = tmdbData.id
	// TODO: we should get images and list them using
	// https://developers.themoviedb.org/3/movies/get-movie-images
	// The user would choose the one he wants
	if (tmdbData.poster_path) {
		movie.value.coverUrl = 'https://image.tmdb.org/t/p/original' + tmdbData.poster_path
	} else {
		movie.value.coverUrl = undefined
	}
	if (tmdbData.backdrop_path) {
		movie.value.backdropUrl = 'https://image.tmdb.org/t/p/original' + tmdbData.backdrop_path
	} else {
		movie.value.backdropUrl = undefined
	}

	// Reset the search
	searchInput.value = ''
	tmdbSearchResults.value = undefined
}

async function saveMovie() {
	const id = await movieService.save(movie.value)
	await movieStore.loadMovies()
	router.push(`/movies/${id}/view`)
}
</script>

<style lang="scss">
.v-MovieEdit {
	text-align: left;

	&__input {
		input {
			font-size: 100%;
			width: 100%;
			max-width: 40em;

			&[type='number'] {
				width: 8em;
			}

			&[type='checkbox'],
			&[type='radio'],
			&[type='date'] {
				width: initial;
				margin-right: 0.25em;
			}
		}
	}

	&__field {
		margin-bottom: 0.75em;

		ul {
			list-style-type: none;
			padding: 0;
			margin: 0;
		}
	}

	&__searchResults {
		display: flex;
		flex-flow: row wrap;
		margin-top: 0.5em !important;
		padding: 0.5em !important;
		border: 1px dashed var(--mew-default-color);

		li {
			width: 12em;
			margin-bottom: 1em;
			margin-right: 1em;
			cursor: pointer;
		}

		img {
			margin-top: .2em;
		}
	}

	&__resultTitle {
		display: block;
		font-weight: bold;
		font-size: 90%;
		margin-bottom: .2em;
	}

	&__resultOrigTitle,
	&__resultYear {
		display: block;
		font-size: 80%;
	}

	&__links {
		display: flex;

		>* {
			flex: 1;
		}

		.v-MoviesDetails__nextLink {
			text-align: right;
		}
	}
}

#v-MovieEdit__typeField label {
	margin-right: 1em;
}
</style>
