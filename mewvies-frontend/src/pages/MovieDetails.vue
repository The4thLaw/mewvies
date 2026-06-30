<template>
	<div>
		<div class="v-MovieDetails" v-if="movie">
			<!-- TODO: add a loading screen -->
			<figure>
				<a v-if="coverUrl" :href="coverUrl">
					<img
						:src="`${coverUrl}?w=300`"
						:srcset="`
							${coverUrl}?w=400 400w,
							${coverUrl}?w=600 600w`"
					>
				</a>
				<div v-if="!coverUrl" class="v-MovieDetails__defaultCover">
					<font-awesome-icon icon="film" />
				</div>
			</figure>

			<div id="v-MovieDetails__backdropWrapper">
				<div v-if="backdropUrl" id="v-MovieDetails__backdrop"
					:style="'background-image: url(' + backdropUrl + ')'" />
			</div>

			<section>
				<h1 class="v-MovieDetails__title">{{ movie.localTitle }}</h1>
				<h2 v-if="movie.type === 'MOVIE' && (actualYear || movie.duration > 0)" class="v-MovieDetails__details">
					({{ actualYear }}<template v-if="actualYear && movie.duration">, </template>
					<template v-if="movie.duration">{{ humanDuration }}</template>)
				</h2>
				<h2 v-if="movie.type === 'TV' && (actualYear || (tmdbData.number_of_episodes && tmdbData.number_of_seasons))"
					class="v-MovieDetails__details">
					({{ actualYear }}
					<template v-if="actualYear && (tmdbData.number_of_episodes && tmdbData.number_of_seasons)">,
					</template>
					<template v-if="tmdbData.number_of_episodes && tmdbData.number_of_seasons">
						{{ $t('field.movie.episodesAndSeasons', {
							ep: tmdbData.number_of_episodes, se:
								tmdbData.number_of_seasons
						}) }}
					</template>)
				</h2>

				<blockquote v-if="tmdbData?.tagline">{{ tmdbData.tagline }}</blockquote>

				<div class="v-MovieDetails__field">
					<label>{{ $t('field.movie.originalTitle') }}</label>
					<div class="v-MovieDetails__value">{{ movie.originalTitle }}</div>
				</div>

				<div class="v-MovieDetails__field">
					<label>{{ $t('field.movie.medium') }}</label>
					<div class="v-MovieDetails__value">{{ movie.medium }}</div>
				</div>

				<div v-if="versions" class="v-MovieDetails__field">
					<label>{{ $t('field.movie.versions') }}</label>
					<div class="v-MovieDetails__value">{{ versions }}</div>
				</div>

				<div class="v-MovieDetails__field">
					<label>{{ $t('field.movie.viewed') }}</label>
					<div class="v-MovieDetails__value">
						<span v-if="movie.viewed">{{ $t('field.movie.viewed.value.true') }}</span>
						<span v-if="!movie.viewed">{{ $t('field.movie.viewed.value.false') }}</span>
					</div>
				</div>

				<div v-if="movie.comment" class="v-MovieDetails__field">
					<label>{{ $t('field.movie.comment') }}</label>
					<div class="v-MovieDetails__value">{{ movie.comment }}</div>
				</div>

				<div v-if="movie.loanedTo && movie.loanDate" class="v-MovieDetails__field">
					<label>{{ $t('field.movie.loan') }}</label>
					<div class="v-MovieDetails__value">
						{{ $t('field.movie.loan.value', { loanedTo: movie.loanedTo, loanDate: movie.loanDate }) }}
					</div>
				</div>

				<div v-if="directors.length > 0" class="v-MovieDetails__field">
					<label>{{ $t('field.movie.directing') }}</label>
					<div class="v-MovieDetails__value">
						<span v-for="(director, index) in directors" :key="index">
							{{ director.name }}<template v-if="index != directors.length - 1">, </template>
						</span>
					</div>
				</div>

				<div v-if="topCast.length > 0" class="v-MovieDetails__field">
					<label>{{ $t('field.movie.actors') }}</label>
					<div class="v-MovieDetails__value">
						<span v-for="(actor, index) in topCast" :key="index">
							{{ actor.name }}<template v-if="actor.character"> ({{ actor.character }})</template>
							<template v-if="index != topCast.length - 1">, </template>
						</span>
					</div>
				</div>

				<div v-if="tmdbData?.overview" class="v-MovieDetails__field">
					<label>{{ $t('field.movie.overview') }}</label>
					<div class="v-MovieDetails__value">
						{{ tmdbData.overview }}
					</div>
				</div>
			</section>
		</div>
		<div class="v-MovieDetails__navigation" v-if="movie">
			<!--<div class="v-MovieDetails__previousLink">
				<router-link v-if="hasPrevious" :to="`/movies/${movie.id - 1}/view`"
					:title="$t('button.nav.previous')"><font-awesome-icon icon="arrow-left" /></router-link>
			</div>-->
			<div class="v-MovieDetails__buttons">
				<router-link :to="`/movies/${movie.id}/edit`" :title="$t('button.movie.edit')">
					<font-awesome-icon icon="edit" />
				</router-link>
				<span :title="$t('button.movie.delete')" class="v-MovieDetails__deleteLink" @click="deleteMovie">
					<font-awesome-icon icon="trash" />
				</span>
			</div>
			<!--TODO: fix this and bind key handlers-->
			<!--<div class="v-MovieDetails__nextLink">
				<router-link v-if="hasNext" :to="`/movies/${movie.id + 1}/view`"
					:title="$t('button.nav.next')"><font-awesome-icon icon="arrow-right" /></router-link>
			</div>-->
		</div>
	</div>
</template>

<script setup lang="ts">
import { minutesToHM } from '@/helpers/time'
import { contextRoot } from '@/myenv'
import { useMovieStore } from '@/stores/movies'
import { useHead } from '@unhead/vue'
import axios from 'axios'
import isDarkColor from 'is-dark-color'
import { useI18n } from 'vue-i18n'
import { onBeforeRouteLeave, useRoute } from 'vue-router'

const { t } = useI18n()

// TODO: https://api.themoviedb.org/3/movie/555?api_key=516adf1e1567058f8ecbf30bf2eb9378&append_to_response=credits

const movie = ref<Movie | undefined>(undefined)
const tmdbData = ref<any>(undefined)
// TODO: use a doubly-linked list
const hasPrevious = ref(false)
const hasNext = ref(false)

useHead({
	title: () => movie.value?.localTitle
})

const coverUrl = computed(() => {
	if (!movie.value?.coverUrl) {
		return undefined
	}
	return (contextRoot === '/' ? '' : contextRoot) + movie.value.coverUrl
})

const backdropUrl = computed(() => {
	if (!movie.value?.backdropUrl) {
		return undefined
	}
	return (contextRoot === '/' ? '' : contextRoot) + movie.value.backdropUrl
})

const actualYear = computed(() => {
	if (!movie.value) {
		return undefined
	}
	if (movie.value.type === 'MOVIE' ||
		tmdbData.value.first_air_date === undefined) {
		return movie.value.year
	}
	let range = tmdbData.value.first_air_date.substr(0, 4)
	if (tmdbData.value.last_air_date) {
		range += ' - ' + tmdbData.value.last_air_date.substr(0, 4)
	}
	return range
})

const humanDuration = computed(() => minutesToHM(movie.value?.duration))

const versions = computed(() => {
	if (!movie.value) {
		return undefined
	}
	const versions = []
	if (movie.value.originalVersion) {
		versions.push(t('field.movie.versions.value.original'))

		if (movie.value.subtitled) {
			versions.push(t('field.movie.versions.value.subtitled.alt'))
		}
	}
	if (movie.value.translated) {
		versions.push(t('field.movie.versions.value.translated'))
	}
	return versions.join(', ')
})

const topCast = computed(() => {
	if (tmdbData.value?.credits && tmdbData.value?.credits.cast) {
		return tmdbData.value.credits.cast.slice(0, 5)
	}
	return []
})

const directors = computed(() => {
	if (tmdbData.value?.credits && tmdbData.value?.credits?.crew) {
		return tmdbData.value.credits.crew.filter(person => person.job === 'Director')
	}
	return []
})

const route = useRoute()
const movieStore = useMovieStore()

function loadData() {
	const id = parseInt(route.params.id as string, 10)
	movie.value = movieStore.indexedMovies[id]

	// TODO: make sure the store is initialized. Maybe make a computed? and a watcher ?
	// Or rather make a global loading screen

	if (!movie.value) {
		console.warn('Could not find movie with id', id)
		return
	}

	loadFromTMDB()

	// TODO: this is not great, as it relies on IDs being continuous
	// Fix this but taking the filtering into account
	//this.hasPrevious = !!this.$store.state.indexedMovies[(id - 1).toString()]
	//this.hasNext = !!this.$store.state.indexedMovies[(id + 1).toString()]

	// Set backdrop color
	let backdropColor = movie.value.backdropSignificantColor
	if (!backdropColor) {
		// Use the cover color as fallback
		backdropColor = movie.value.coverSignificantColor
	}
	// TODO: use the significant color if contrasted enough
	const backdropContrast = isDarkColor(backdropColor) ? '#fff' : '#000'
	document.querySelector('#c-App').style.setProperty('--backdrop-color', backdropColor)
	document.querySelector('#c-App').style.setProperty('--backdrop-contrast-color', backdropContrast)
}

watch(route, loadData)

function loadFromTMDB() {
	tmdbData.value = undefined
	if (!movie.value?.tmdbID) {
		return
	}
	// Re-fetch detailed data
	axios.get(import.meta.env.VITE_TMDB_API_URL + movie.value.type.toLowerCase() + '/' + movie.value.tmdbID, {
		params: {
			api_key: import.meta.env.VITE_TMDB_API_KEY,
			language: import.meta.env.VITE_TMDB_LANGUAGE,
			append_to_response: 'credits'
		}
	}).then(response => {
		tmdbData.value = response.data
	}).catch(response => {
		console.log(response)
	})
}

function deleteMovie() {
	if (confirm('Supprimer ce film ?')) {
		/*this.$store.dispatch('deleteMovie', this.movie).then(() => {
			this.$router.push({ path: `/` })
		}).catch((details) => {
			console.error('Failed to delete the movie', details)
			// Redirect anyway
			this.$router.push({ path: `/` })
		})*/
	}
}

loadData()

onBeforeRouteLeave((to, from, next) => {
	document.querySelector('#c-App').style.removeProperty('--backdrop-color')
	document.querySelector('#c-App').style.removeProperty('--backdrop-contrast-color')
	next()
})

</script>

<style lang="scss">
body {
	// To align the backdrop on the body
	position: relative;
}

/* This wrapper prevents scrolling even though the backdrop has negative positioning */
#v-MovieDetails__backdropWrapper {
	position: absolute;
	z-index: -2;
	top: 0;
	left: 0;
	bottom: 0;
	right: 0;
	overflow: hidden;
}

#v-MovieDetails__backdrop {
	position: absolute;
	z-index: -1;
	/* Aligning to -5px allows to get rid of the white blur at the edge: we crop it */
	top: -5px;
	left: -5px;
	bottom: -5px;
	right: -5px;
	background-size: cover;
	filter: blur(8px);
	opacity: 0.3;
}

.v-MovieDetails {
	text-align: left;
	display: flex;

	blockquote {
		font-style: italic;
		margin: 0 0 2em 0;
		padding: 0 0 0 1em;
		border-left: 3px solid var(--backdrop-color, #512da8);
	}

	figure {
		margin: 0;

		img {
			/* Allow the browser to reserve the space */
			width: 300px;
		}
	}

	&__defaultCover {
		color: #999;
		font-size: 500%;
	}

	section {
		flex: 1;
		padding-left: 2em;
	}

	&__title {
		margin: 0;
	}

	&__details {
		font-size: 80%;
		color: #333;
		font-weight: normal;
		margin: 0;
		padding: 0;
		margin-bottom: 2em;
	}

	&__field {
		margin-bottom: 1em;

		label {
			font-weight: bold;
		}
	}

	&__deleteLink {
		cursor: pointer;
	}

	&__navigation {
		margin-top: 1em;
		display: flex;
		font-size: 200%;

		a {
			color: inherit;
		}

		a:hover {
			text-decoration: none;
		}

		>* {
			flex: 1;
		}

		.v-MovieDetails__previousLink {
			text-align: left;
		}

		.v-MovieDetails__nextLink {
			text-align: right;
		}

		.v-MovieDetails__buttons :first-child {
			margin-right: 1em;
		}
	}
}

@media screen and (max-width: 450px) {
	.v-MovieDetails {
		flex-direction: column;

		figure {
			margin: auto;
		}

		section {
			padding: 0;
		}
	}
}
</style>
