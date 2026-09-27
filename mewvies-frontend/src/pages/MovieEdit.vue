<template>
	<div class="v-MovieEdit">
		<form @submit.prevent="saveMovie">
			<b-field :label="$t('field.movie.type')">
				<b-radio v-model="movie.type" name="movieType" native-value="MOVIE">
					{{ $t('field.movie.type.movie') }}
				</b-radio>
				<b-radio v-model="movie.type" name="movieType" native-value="TV">
					{{ $t('field.movie.type.tv') }}
				</b-radio>
			</b-field>

			<b-field :label="$t('actions.searchTMDB')">
				<b-input v-model="searchInput" @input="searchTMDB" />
			</b-field>
			<ul v-if="tmdbSearchResults?.length" class="v-MovieEdit__searchResults">
				<!-- TODO: change styling, gather more information, paginate -->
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

			<b-field :label="$t('field.movie.localTitle')">
				<b-input v-model="movie.localTitle" required />
			</b-field>

			<b-field :label="$t('field.movie.originalTitle')">
				<b-input v-model="movie.originalTitle" required />
			</b-field>

			<b-field :label="$t('field.movie.sortTitle')">
				<b-input v-model="movie.sortTitle" />
			</b-field>

			<b-field :label="$t('field.movie.groupingName')">
				<b-autocomplete
					v-model="movie.groupingName"
					ref="autocomplete"
					:data="movieStore.groupings"
					:open-on-focus="true"
				/>
            </b-field>

            <b-field :label="$t('field.movie.groupingNumber')" v-if="movie.groupingName">
                <b-numberinput v-model="movie.groupingNumber" :required="!!movie.groupingName" />
            </b-field>

			<b-field v-if="movie.type === 'MOVIE'" :label="$t('field.movie.duration.edit')">
				<b-numberinput v-model="movie.duration" />
			</b-field>

			<b-field :label="$t('field.movie.year')">
				<b-numberinput v-model="movie.year" />
			</b-field>

			<b-field :label="$t('field.movie.medium')">
				<b-select v-model="movie.medium" required>
						<option value="Blu-Ray">Blu-Ray</option>
						<option value="DVD">DVD</option>
						<option value="DVD Rip">DVD Rip</option>
						<option value="AVI">AVI</option>
				</b-select>
			</b-field>

			<b-field :label="$t('field.movie.versions')">
				<b-checkbox v-model="movie.originalVersion">{{ $t('field.movie.versions.value.original') }}</b-checkbox>
				<b-checkbox v-model="movie.translated">{{ $t('field.movie.versions.value.translated') }}</b-checkbox>
				<b-checkbox v-model="movie.subtitled">{{ $t('field.movie.versions.value.subtitled') }}</b-checkbox>
			</b-field>

			<b-field>
				<b-checkbox v-model="movie.viewed">{{ $t('field.movie.viewed') }}</b-checkbox>
			</b-field>

			<b-field :label="$t('field.movie.comment')">
				<b-input v-model="movie.comment" />
			</b-field>

			<b-field :label="$t('field.movie.loanedTo')">
				<b-input v-model="movie.loanedTo" />
			</b-field>

			<b-field :label="$t('field.movie.loanDate')">
				<b-datepicker
					v-model="movie.loanDate"
					:show-week-number="false"
					locale="fr"
					icon="calendar-today"
					:icon-right="movie.loanDate ? 'close-circle' : ''"
					icon-right-clickable
					@icon-right-click="movie.loanDate = undefined"
					trap-focus
				/>
			</b-field>

			<div class="v-MovieEdit__actions">
				<b-button type="is-primary" @click="saveMovie">
					{{ $t('button.movie.save') }}
				</b-button>
			</div>
		</form>
	</div>
</template>

<script setup lang="ts">
import movieService from '@/services/movie-service'
import tmdb from '@/services/tmdb'
import { useMovieStore } from '@/stores/movies'
import { useUiStore } from '@/stores/ui'
import type { MovieDetails, MovieResultItem, TVSeriesDetails, TVSeriesResultItem } from '@lorenzopant/tmdb'
import { useHead } from '@unhead/vue'
import debounce from 'lodash.debounce'
import { useI18n } from 'vue-i18n'
import { useRoute, useRouter } from 'vue-router'

const { t } = useI18n()
const route = useRoute()
const router = useRouter()
const movieStore = useMovieStore()
const ui = useUiStore()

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
	ui.loading = true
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
	ui.loading = false
}

loadData()
watch(route, loadData)

const searchTMDB = debounce(async (e) => {
	if (!e.target.value || e.target.value.length <= 3) {
		console.debug('Value too short to search for')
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
	ui.loading  = true
	const id = await movieService.save(movie.value)
	await movieStore.loadMovies()
	router.push(`/movies/${id}/view`)
	ui.loading  = false
}

function inferSortTitle(title: string | undefined): string {
	const particle = /^(le |la |les |l'|un |une |des |d'|the |a )/i
	if (title?.match(particle)) {
		return title.replace(particle, '')
	}
	return ''
}

watch(() => movie.value.localTitle, (newVal, oldVal) => {
	// Normalize sort values
	oldVal = oldVal ?? ''
	const currentSort = movie.value.sortTitle ?? ''

	const oldSort = inferSortTitle(oldVal)
	if (oldSort === currentSort) {
		// The value was not overridden manually, we can replace it
		movie.value.sortTitle = inferSortTitle(newVal)
	}
})
</script>

<style lang="scss">
.v-MovieEdit {
	text-align: left;
	max-width: 50em;
	margin: auto;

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

	&__actions {
		display: flex;
		justify-content: space-around;
		margin-top: 2em;
	}
}

#v-MovieEdit__typeField label {
	margin-right: 1em;
}
</style>
