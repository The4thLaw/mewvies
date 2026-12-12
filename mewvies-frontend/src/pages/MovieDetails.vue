<template>
	<div ref="details">
		<div v-if="movie?.id" class="v-MovieDetails__editMenu">
			<b-dropdown position="is-bottom-left" aria-role="list">
				<template #trigger>
					<b-button icon-right="dots-vertical" />
				</template>

				<b-dropdown-item
					v-if="!watcherStore.isFavouriteOfCurrentWatcher(movie)" aria-role="listitem"
					@click="watcherStore.addToFavourites(movie)"
				>
					<MdiIcon :path="mdiHeart" />
					{{ $t('button.movie.addFavourite') }}
				</b-dropdown-item>
				<b-dropdown-item
					v-else aria-role="listitem"
					@click="watcherStore.removeFromFavourites(movie)"
				>
					<MdiIcon :path="mdiHeart" />
					{{ $t('button.movie.removeFavourite') }}
				</b-dropdown-item>

				<b-dropdown-item
					v-if="!watcherStore.isInWatchListOfCurrentWatcher(movie)" aria-role="listitem"
					@click="watcherStore.addToWatchList(movie)"
				>
					<MdiIcon :path="mdiEye" />
					{{ $t('button.movie.addWatch') }}
				</b-dropdown-item>
				<b-dropdown-item
					v-else aria-role="listitem"
					@click="watcherStore.removeFromWatchList(movie)"
				>
					<MdiIcon :path="mdiEye" />
					{{ $t('button.movie.removeWatch') }}
				</b-dropdown-item>

				<b-dropdown-item has-link aria-role="listitem">
					<router-link :to="`/movies/${movie.id}/edit`" >
						<MdiIcon :path="mdiPencil" />
						{{ $t('button.movie.edit') }}
					</router-link>
				</b-dropdown-item>

				<b-dropdown-item aria-role="listitem" @click="deleteMovie">
					<MdiIcon :path="mdiDelete" />
					{{ $t('button.movie.delete') }}
				</b-dropdown-item>
			</b-dropdown>

		</div>
		<div class="v-MovieDetails" v-if="movie">
			<figure>
				<img
					v-if="coverUrl"
					:src="`${coverUrl}&w=300`"
					:srcset="`
						${coverUrl}&w=400 400w,
						${coverUrl}&w=600 600w`"
					v-fullscreen-image="{
						imageUrl: coverUrl,
						withDownload: false,
						maxHeight: '100vh'
					}"
					:alt="$t('tmdb.search.poster.for', {title: movie.localTitle})"
				>
				<div v-if="!coverUrl" class="v-MovieDetails__defaultCover">
					<MdiIcon :path="mdiMovieOpen" />
				</div>
			</figure>

			<div id="v-MovieDetails__backdropWrapper">
				<div v-if="backdropUrl" id="v-MovieDetails__backdrop"
					:style="'background-image: url(' + backdropUrl + ')'" />
			</div>

			<section>
				<b-notification
					v-if="!settings.tmdbKey"
					type="is-warning"
					has-icon
					role="alert"
				>
					{{ $t('tmdb.warning.noKey') }}
				</b-notification>

				<h1 class="v-MovieDetails__title">{{ movie.localTitle }}</h1>



				<h2 v-if="movie.type === 'MOVIE' && (actualYear || movie.duration > 0)" class="v-MovieDetails__details">
					({{ actualYear }}<template v-if="actualYear && movie.duration">, </template>
					<template v-if="movie.duration">{{ humanDuration }}</template>)
				</h2>
				<h2 v-if="movie.type === 'TV' && (actualYear || (tmdbSeriesData?.number_of_episodes && tmdbSeriesData?.number_of_seasons))"
					class="v-MovieDetails__details">
					({{ actualYear }}<template v-if="actualYear && (tmdbSeriesData?.number_of_episodes && tmdbSeriesData?.number_of_seasons)">,
					</template>
					<template v-if="tmdbSeriesData?.number_of_episodes && tmdbSeriesData?.number_of_seasons">
						{{ $t('field.movie.episodesAndSeasons', {
							ep: tmdbSeriesData?.number_of_episodes, se:
								tmdbSeriesData?.number_of_seasons
						}) }}
					</template>)
				</h2>

				<blockquote v-if="movie.type === 'MOVIE' && tmdbMovieData?.tagline">{{ tmdbMovieData.tagline }}</blockquote>

				<div
					v-if="watcherStore.watchersWhoFavourited(movie)?.length"
					class="v-MovieDetails__field v-MovieDetails__favourite"
				>
					<div class="field-label">{{ $t('field.movie.favouriteOf') }}</div>
					<div class="v-MovieDetails__value">
						<b-tooltip
							v-for="w in watcherStore.watchersWhoFavourited(movie)" :key="w.id"
							:label="w.name">
							<WatcherAvatar :data="w.avatar" size="small" />
						</b-tooltip>
					</div>
				</div>

				<div class="v-MovieDetails__field">
					<div class="field-label">{{ $t('field.movie.originalTitle') }}</div>
					<div class="v-MovieDetails__value">{{ movie.originalTitle }}</div>
				</div>

				<div class="v-MovieDetails__field" v-if="movie.groupingName">
					<div class="field-label">{{ $t('field.movie.groupingName') }}</div>
					<div class="v-MovieDetails__value">{{ movie.groupingName }}</div>
				</div>

				<div class="v-MovieDetails__field">
					<div class="field-label">{{ $t('field.movie.medium') }}</div>
					<div class="v-MovieDetails__value" v-if="movie.medium !== 'AVI'">{{ movie.medium }}</div>
					<div class="v-MovieDetails__value" v-else>{{ $t('field.movie.medium.value.AVI') }}</div>

				</div>

				<div v-if="versions" class="v-MovieDetails__field">
					<div class="field-label">{{ $t('field.movie.versions') }}</div>
					<div class="v-MovieDetails__value">{{ versions }}</div>
				</div>

				<div class="v-MovieDetails__field">
					<div class="field-label">{{ $t('field.movie.viewed') }}</div>
					<div class="v-MovieDetails__value">
						<span>
							{{ $t(`field.movie.viewed.value.${!watcherStore.isInWatchListOfCurrentWatcher(movie)}`) }}
						</span>
					</div>
				</div>

				<div v-if="movie.comment" class="v-MovieDetails__field">
					<div class="field-label">{{ $t('field.movie.comment') }}</div>
					<div class="v-MovieDetails__value">{{ movie.comment }}</div>
				</div>

				<div v-if="movie.loanedTo && movie.loanDate" class="v-MovieDetails__field">
					<div class="field-label">{{ $t('field.movie.loan') }}</div>
					<div class="v-MovieDetails__value">
						{{ $t('field.movie.loan.value', { loanedTo: movie.loanedTo, loanDate: movie.loanDate }) }}
					</div>
				</div>

				<div v-if="directors.length > 0" class="v-MovieDetails__field">
					<div class="field-label">{{ $t('field.movie.directing') }}</div>
					<div class="v-MovieDetails__value">
						<span v-for="(director, index) in directors" :key="index">
							{{ director.name }}<template v-if="index != directors.length - 1">, </template>
						</span>
					</div>
				</div>

				<div v-if="topCast.length > 0" class="v-MovieDetails__field">
					<div class="field-label">{{ $t('field.movie.actors') }}</div>
					<div class="v-MovieDetails__value">
						<span v-for="(actor, index) in topCast" :key="index">
							{{ actor.name }}
							<template v-if="'character' in actor && actor.character"> ({{ actor.character }})</template>
							<template v-if="'roles' in actor && actor.roles.length"> ({{ actor.roles[0]?.character }})</template>
							<template v-if="index != topCast.length - 1">, </template>
						</span>
					</div>
				</div>

				<div v-if="tmdbMovieData?.budget" class="v-MovieDetails__field">
					<div class="field-label">{{ $t('field.movie.budget') }}</div>
					<div class="v-MovieDetails__value">
						{{ n(tmdbMovieData.budget) }} $
					</div>
				</div>

				<div v-if="tmdbData?.overview" class="v-MovieDetails__field">
					<div class="field-label">{{ $t('field.movie.overview') }}</div>
					<p class="v-MovieDetails__value">
						{{ tmdbData.overview }}
					</p>
				</div>

				<div v-if="mainTrailer" class="v-MovieDetails__field">
					<div class="field-label">{{ $t('field.movie.mainTrailer') }}</div>
					<div>
						<iframe
							class="v-MovieDetails__trailer" type="text/html"
							:title="$t('field.movie.mainTrailer')"
							:src="`https://www.youtube.com/embed/${mainTrailer.key}?autoplay=0&cc_lang_pref=fr&cc_load_policy=1&rel=0`"
							></iframe>
					</div>
				</div>

				<div v-if="otherTrailers?.length" class="v-MovieDetails__field">
					<div class="field-label">{{ $t('field.movie.otherTrailers') }}</div>
					<ul>
						<li v-for="t in otherTrailers" :key="t.key">
							<a :href="`https://www.youtube.com/watch?v=${t.key}`" class="link" target="_blank">
								{{ t.name }}
							</a>
						</li>
					</ul>
				</div>
			</section>
		</div>
		<div class="v-MovieDetails__navigation" v-if="movie">
			<div class="v-MovieDetails__previousLink">
				<router-link v-if="movie.previous" :to="`/movies/${movie.previous.id}/view`"
					:title="$t('button.nav.previous')"><MdiIcon :path="mdiArrowLeft" /></router-link>
			</div>
			<div class="v-MovieDetails__nextLink">
				<router-link v-if="movie.next" :to="`/movies/${movie.next.id}/view`"
					:title="$t('button.nav.next')"><MdiIcon :path="mdiArrowRight" /></router-link>
			</div>
		</div>
	</div>
</template>

<script setup lang="ts">
import { minutesToHM } from '@/helpers/time'
import { contextRoot } from '@/myenv'
import { useTmdb } from '@/services/tmdb'
import { useMovieStore } from '@/stores/movies'
import { useSettingsStore } from '@/stores/settings'
import { useWatcherStore } from '@/stores/watcher'
import { type MovieCredits, type MovieDetails, type TVAggregateCredits, type TVSeriesDetails, type VideoItem } from '@lorenzopant/tmdb'
import { mdiArrowLeft, mdiArrowRight, mdiDelete, mdiEye, mdiHeart, mdiMovieOpen, mdiPencil } from '@mdi/js'
import { useHead, type ResolvableLink } from '@unhead/vue'
import { useSwipe } from '@vueuse/core'
import { storeToRefs } from 'pinia'
import { useI18n } from 'vue-i18n'
import { onBeforeRouteLeave, useRoute, useRouter } from 'vue-router'

const CSS_VAR_BACKDROP_CONTRAST_COLOR = '--backdrop-contrast-color'
const CSS_VAR_BACKDROP_COLOR = '--backdrop-color'

const { t, n } = useI18n()
const { settings } = storeToRefs(useSettingsStore())

const movie = ref<Movie | undefined>(undefined)
const tmdbData = ref<MovieDetails | TVSeriesDetails | undefined>(undefined)
const tmdbMovieData = computed(() => {
	if (!tmdbData.value) {
		return undefined
	}
	return tmdbData.value as MovieDetails
})
const tmdbSeriesData = computed(() => {
	if (!tmdbData.value) {
		return undefined
	}
	return tmdbData.value as TVSeriesDetails
})
const tmdbCredits = ref<MovieCredits | TVAggregateCredits | undefined>(undefined)
const mainTrailer = ref<VideoItem | undefined>(undefined)
const otherTrailers = ref<VideoItem[] | undefined>(undefined)

const backdropColor = computed(() => {
	// Set backdrop color
	let color = movie.value?.coverSignificantColor
	if (!color) {
		// Use the cover color as fallback
		color = movie.value?.backdropSignificantColor
	}
	return color
})

useHead({
	title: () => movie.value?.localTitle,
	meta() {
		if (backdropColor.value) {
			return [
				{
					name: 'theme-color',
					content: backdropColor.value
				}
			]
		}
		return []
	},
	link() {
		const links: ResolvableLink[] = []
		if (movie.value?.previous) {
			links.push({
				rel: 'prefetch',
				href: router.resolve(`/movies/${movie.value.previous.id}/view`).href
			})
		}
		if (movie.value?.next) {
			links.push({
				rel: 'prefetch',
				href: router.resolve(`/movies/${movie.value.next.id}/view`).href
			})
		}
		return links
	}
})

const coverUrl = computed(() => {
	if (!movie.value?.coverUrl) {
		return undefined
	}
	const ctx = contextRoot === '/' ? '' : contextRoot
	return `${ctx}${movie.value.coverUrl}?v=${movie.value.version}`
})

const backdropUrl = computed(() => {
	if (!movie.value?.backdropUrl) {
		return undefined
	}
	const ctx = contextRoot === '/' ? '' : contextRoot
	return `${ctx}${movie.value.backdropUrl}?v=${movie.value.version}`
})

const actualYear = computed(() => {
	if (!movie.value) {
		return undefined
	}
	if (movie.value.type === 'MOVIE' ||
		(tmdbData.value as TVSeriesDetails)?.first_air_date === undefined) {
		return movie.value.year
	}
	const series = tmdbData.value as TVSeriesDetails
	let range = series.first_air_date.substring(0, 4)
	if (series.last_air_date) {
		range += ' - ' + series.last_air_date.substring(0, 4)
	}
	return range
})

const humanDuration = computed(() => minutesToHM(movie.value?.duration))

const versions = computed(() => {
	if (!movie.value) {
		return undefined
	}
	const vers = []
	if (movie.value.originalVersion) {
		vers.push(t('field.movie.versions.value.original'))

		if (movie.value.subtitled) {
			vers.push(t('field.movie.versions.value.subtitled.alt'))
		}
	}
	if (movie.value.translated) {
		vers.push(t('field.movie.versions.value.translated'))
	}
	return vers.join(', ')
})

const topCast = computed(() => {
	if (tmdbCredits.value?.cast) {
		return tmdbCredits.value.cast.slice(0, 5)
	}
	return []
})

const directors = computed(() => {
	if (movie.value?.type !== 'MOVIE') {
		return []
	}
	if (tmdbCredits.value?.crew) {
		return (tmdbCredits.value as MovieCredits).crew.filter(person => person.job === 'Director')
	}
	return []
})

const route = useRoute()
const movieStore = useMovieStore()
const watcherStore = useWatcherStore()

watch(() => movieStore.indexedMovies, loadData)

async function loadData() {
	movie.value = undefined
	tmdbData.value = undefined
	tmdbCredits.value = undefined
	mainTrailer.value = undefined
	otherTrailers.value = undefined

	// We need to wait for the next tick, else the image is not removed and added to the DOM and
	// f-fullscreen-image is not reset
	await nextTick()

	const id = Number.parseInt(route.params.id as string, 10)
	movie.value = movieStore.indexedMovies[id]

	if (!movie.value) {
		console.warn('Could not find movie with id', id)
		return
	}

	await loadFromTMDB()

	// TODO: use the significant color if contrasted enough
	//const backdropContrast = (backdropColor !== undefined && isDarkColor(backdropColor)) ? '#fff' : '#000'
	const backdropContrast = '#fff'
	const bodyElement = document.querySelector('body') as HTMLBodyElement
	if (bodyElement) {
		if (backdropColor.value) {
			bodyElement.style.setProperty(CSS_VAR_BACKDROP_COLOR, backdropColor.value)
		} else {
			bodyElement.style.removeProperty(CSS_VAR_BACKDROP_COLOR)
		}
		bodyElement.style.setProperty(CSS_VAR_BACKDROP_CONTRAST_COLOR, backdropContrast)
	}
}

watch(route, loadData)

onUnmounted(() => {
	const bodyElement = document.querySelector('body') as HTMLBodyElement
	bodyElement.style.removeProperty(CSS_VAR_BACKDROP_COLOR)
	bodyElement.style.removeProperty(CSS_VAR_BACKDROP_CONTRAST_COLOR)
})

const tmdb = useTmdb()

async function loadFromTMDB() {
	if (!settings.value.tmdbKey) {
		return;
	}

	tmdbData.value = undefined
	if (!movie.value?.tmdbID) {
		return
	}
	// Re-fetch detailed data
	if (movie.value.type === 'MOVIE') {
		tmdbData.value = await tmdb.api.value.movies.details({movie_id : movie.value.tmdbID})
		tmdbCredits.value = await tmdb.api.value.movies.credits({movie_id : movie.value.tmdbID})
		const trailers = await tmdb.loadTrailers(movie.value.tmdbID)
		mainTrailer.value = trailers.mainTrailer
		otherTrailers.value = trailers.otherTrailers
	} else {
		tmdbData.value = await tmdb.api.value.tv_series.details({series_id : movie.value.tmdbID})
		tmdbCredits.value = await tmdb.api.value.tv_series.aggregate_credits({series_id : movie.value.tmdbID})
	}
}

const router = useRouter()
const swipeTarget = useTemplateRef('details')
useSwipe(swipeTarget, {
	onSwipeEnd(e, direction) {
		if (direction === 'left' && movie.value?.next) {
			void router.push(`/movies/${movie.value.next.id}/view`)
		}
		else if (direction === 'right' && movie.value?.previous) {
			void router.push(`/movies/${movie.value.previous.id}/view`)
		}
	},
})

async function deleteMovie() {
	if (movie.value && confirm(t('button.movie.delete.confirm'))) {
		await movieStore.deleteMovie(movie.value)
		void router.push('/')
	}
}

void loadData()

onBeforeRouteLeave((to, from, next) => {
	const appElement = document.querySelector('#c-App') as HTMLDivElement
	if (appElement) {
		appElement.style.removeProperty(CSS_VAR_BACKDROP_COLOR)
		appElement.style.removeProperty(CSS_VAR_BACKDROP_CONTRAST_COLOR)
	}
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
		border-left: 3px solid var(--backdrop-color, var(--mew-default-color));
	}

	figure {
		margin: 0;

		img {
			/* Allow the browser to reserve the space */
			width: 300px;
		}
	}

	&__editMenu {
		float: right;

		.dropdown-trigger button {
			background-color: var(--backdrop-color, var(--mew-default-color));
			color: contrast-color(var(--backdrop-color, var(--mew-default-color)));
		}

		.dropdown-item, .has-link {
			display: flex;
			gap: .5em;
			align-items: center;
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
		color: var(--mew-text-faded-color);
		font-weight: normal;
		margin: 0;
		padding: 0;
		margin-bottom: 2em;
	}

	&__field {
		margin-bottom: 1em;
	}

	&__favourite &__value {
		display: flex;
		gap: .5em;
	}

	&__value {
		margin-top: .25em;
	}

	p.v-MovieDetails__value {
		margin: .25em 0 0 0;
		line-height: 1.35;
	}

	&__navigation {
		margin-top: 1em;
		display: flex;
		font-size: 200%;

		a, span {
			background: var(--backdrop-color, var(--mew-default-color));
			display: inline-block;
			height: 40px;
			width: 40px;
			text-align: center;
			border-radius: 5px;

			.c-MdiIcon {
				// First is a fallback
				color: var(--backdrop-contrast-color, var(--mew-default-contrast));
				color: contrast-color(var(--backdrop-color, var(--mew-default-color)));
			}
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
	}

	&__trailer {
		width: 100%;
		max-width: 800px;
		aspect-ratio: 16/9;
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
