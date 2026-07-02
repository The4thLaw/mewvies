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
					<input id="searchInput" @input="searchTMDB">
				</div>
				<ul v-if="tmdbSearchResults" class="v-MovieEdit__searchResults">
					<li v-for="searchResult in tmdbSearchResults" :key="searchResult.id"
						@click="selectMovie(searchResult.id)">
						<template v-if="movie.type === 'MOVIE'">
							{{ searchResult.title }}
							<span v-if="searchResult.title !== searchResult.original_title"
								class="v-MovieEdit__resultOrigTitle">
								{{ searchResult.original_title }}
							</span>
							<span v-if="searchResult.release_date" class="v-MovieEdit__resultYear">
								({{ searchResult.release_date.substr(0, 4) }})
							</span>
							<img v-if="searchResult.poster_path"
								:src="'http://image.tmdb.org/t/p/w92/' + searchResult.poster_path">
						</template>
						<template v-if="movie.type === 'TV'">
							{{ searchResult.name }}
							<span v-if="searchResult.first_air_date" class="v-MovieEdit__resultYear">
								({{ searchResult.first_air_date.substr(0, 4) }})
							</span>
						</template>
					</li>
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
import { useMovieStore } from '@/stores/movies'
import { useHead } from '@unhead/vue'
import { useI18n } from 'vue-i18n'
import { useRoute } from 'vue-router'

const { t } = useI18n()
const route = useRoute()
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

const tmdbSearchResults = ref<any>(undefined)

useHead({
	title: () => movie.value.id ? movie.value.localTitle : t('nav.top.add')
})

function loadData() {
	movie.value = getDefaultMovie()

	const id = parseInt(route.params.id as string, 10)
	if (id) {
		// TODO: load fresh from the server to avoid issues
		const loaded = movieStore.indexedMovies[id]
		if (!loaded) {
			console.warn('Could not find movie with id', id)
			return
		}
		movie.value = loaded
	}
}

loadData()
watch(route, loadData)

/*
	created() {
		const self = this

		// fetch the data when the view is created and the data is
		// already being observed
		this.fetchData()

		// See https://stackoverflow.com/a/49780382/109813
		this.searchTMDB = debounce((e) => {
			if (!e.target.value || e.target.value.length <= 3) {
				console.log('Value too short to search for')
				this.tmdbSearchResults = null
				return
			}

			axios.get(process.env.VUE_APP_TMDB_API_URL + 'search/' + self.movie.type.toLowerCase(), {
				params: {
					api_key: process.env.VUE_APP_TMDB_API_KEY,
					language: process.env.VUE_APP_TMDB_LANGUAGE,
					query: e.target.value
				}
			}).then(response => {
				console.log(response.data.results)
				self.tmdbSearchResults = response.data.results
			})
		}, 500)
	},

	methods: {
		selectMovie(tmdbid) {
			const self = this

			// Re-fetch detailed data
			axios.get(process.env.VUE_APP_TMDB_API_URL + this.movie.type.toLowerCase() + '/' + tmdbid, {
				params: {
					api_key: process.env.VUE_APP_TMDB_API_KEY,
					language: process.env.VUE_APP_TMDB_LANGUAGE
				}
			}).then(response => {
				const m = response.data
				// console.log(m)

				const isTv = self.movie.type === 'TV'

				this.movie.tmdbID = m.id
				this.movie.localTitle = isTv ? m.name : m.title
				this.movie.originalTitle = isTv ? m.original_name : m.original_title
				this.movie.duration = isTv ? null : m.runtime
				this.movie.year = (isTv ? m.first_air_date : m.release_date).substr(0, 4)
				// TODO: we should get images and list them using
				// https://developers.themoviedb.org/3/movies/get-movie-images
				// The user would choose the one he wants
				if (m.poster_path) {
					this.movie.coverUrl = 'https://image.tmdb.org/t/p/original' + m.poster_path
				} else {
					this.movie.coverUrl = null
				}
				if (m.backdrop_path) {
					this.movie.backdropUrl = 'https://image.tmdb.org/t/p/original' + m.backdrop_path
				} else {
					this.movie.backdropUrl = null
				}

				// Reset the search
				document.getElementById('searchInput').value = ''
				this.tmdbSearchResults = null
			})
		},

		saveMovie() {
			this.$store.dispatch('saveMovie', this.movie).then(id => {
				this.$router.push({ path: `/movies/${id}/view` })
			})
		}
	}
}
*/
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
