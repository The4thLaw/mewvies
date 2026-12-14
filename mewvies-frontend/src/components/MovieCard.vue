<template>
	<router-link :to="`/movies/${movie.id}/view`" class="c-MovieCard">
		<div v-if="coverUrl"
			:style="`background-color: ${coverColorOpaque}; background-image: image-set(url(${coverUrl}&w=200) 1x, url(${coverUrl}&w=400) 2x)`"
			class="c-MovieCard__cover">
			<div v-if="watcherStore.isFavouriteOfCurrentWatcher(movie)" class="c-MovieCard__favouriteFlag">
				<MdiIcon :path="mdiHeart"  />
			</div>
		</div>
		<div v-else class="c-MovieCard__defaultCover">
			<div v-if="watcherStore.isFavouriteOfCurrentWatcher(movie)" class="c-MovieCard__favouriteFlag">
				<MdiIcon :path="mdiHeart"  />
			</div>
			<MdiIcon :path="mdiMovieOpen" />
		</div>
		<legend :style="`color: ${cardTextColor}`">
			<span class="c-MovieCard__title">{{ movie.localTitle }}</span>
			<span v-if="movie.year" class="c-MovieCard__year">{{ movie.year }}</span>
			<span v-if="movie.duration" class="c-MovieCard__duration">{{ humanDuration }}</span>
		</legend>
	</router-link>
</template>

<script setup lang="ts">
import { minutesToHM } from '@/helpers/time'
import { contextRoot } from '@/myenv'
import { useSettingsStore } from '@/stores/settings'
import { useWatcherStore } from '@/stores/watcher'
import { mdiHeart, mdiMovieOpen } from '@mdi/js'
import { useMediaQuery } from '@vueuse/core'
import ColorContrastChecker from 'color-contrast-checker'
import hexToRgba from 'hex-to-rgba'

const DESIRED_CONTRAST_LEVEL = 2.6

const watcherStore = useWatcherStore()

const props = defineProps<{
	movie: Movie
}>()

const coverUrl = computed(() => {
	if (!props.movie.coverUrl) {
		return null
	}
	const ctx = contextRoot === '/' ? '' : contextRoot
	return `${ctx}${props.movie.coverUrl}?v=${props.movie.version}`
})

const coverColorOpaque = computed(() => {
	if (!props.movie.coverDominantColor) {
		return 'rgba(128, 128, 128, 1)'
	}
	return hexToRgba(props.movie.coverDominantColor, 1)
})

const humanDuration = computed(() => minutesToHM(props.movie.duration))

const cardTextColor = ref('var(--mew-text-color)')
function setCardTextColor() {
	const ccc = new ColorContrastChecker()
	const cardBgColor = getComputedStyle(document.querySelector('html')!).getPropertyValue('--mew-card-background')

	if (props.movie.backdropSignificantColor &&
			ccc.isLevelCustom(props.movie.backdropSignificantColor, cardBgColor, DESIRED_CONTRAST_LEVEL)) {
		cardTextColor.value = props.movie.backdropSignificantColor
	} else if (props.movie.backdropDominantColor &&
			ccc.isLevelCustom(props.movie.backdropDominantColor, cardBgColor, DESIRED_CONTRAST_LEVEL)) {
		cardTextColor.value = props.movie.backdropDominantColor
	} else {
		cardTextColor.value = 'var(--mew-text-color)'
	}
}
setCardTextColor()
watch(props.movie, setCardTextColor)
const preferDarkMedia = useMediaQuery('(prefers-color-scheme: dark)')
watch(preferDarkMedia, setCardTextColor)
const settingsStore = useSettingsStore()
watch(() => settingsStore.settings.colorMode, setCardTextColor)

</script>

<style lang="scss">
#main {
	a.c-MovieCard {
		text-decoration: none;
	}
}

.c-MovieCard {
	--mew-movie-card-width: 200px;
	--mew-movie-card-radius: var(--mew-card-radius);

	min-width: 100px;
	width: var(--mew-movie-card-width);
	max-width: 40vw;
	height: fit-content;
	border-radius: var(--mew-movie-card-radius);
	box-shadow: 0px 4px 6px -1px var(--mew-card-shadow-color);
	overflow: hidden;
	display: flex;
	flex-direction: column;

	>div {
		width: 100%;
		aspect-ratio: 2/3;
		background-size: cover;
		background-position: 50% 50%;
	}

	legend {
		border: 1px solid var(--mew-card-border-color);
		border-top: 0;
		border-bottom-left-radius: var(--mew-movie-card-radius);
		border-bottom-right-radius: var(--mew-movie-card-radius);
		background: var(--mew-card-background);
		width: 100%;
		padding: .5em .75em;
		text-align: left;
		color: var(--mew-text-color);
		font-size: 90%;
		flex: 1;

		>span {
			display: block;
		}

		.c-MovieCard__title {
			font-weight: bold;
			margin-bottom: .5em;
		}

		.c-MovieCard__year,
		.c-MovieCard__duration {
			font-size: 85%;
		}
	}
}

.c-MovieCard__favouriteFlag {
	float: right;
	margin-top: 0.5em;
	margin-right: 0.5em;
}

.c-MovieCard.c-MovieCard--skeleton {
	min-height: 280px;
	height: initial;
	background: var(--mew-menu-bg-color);
	animation: pulsate 4s ease-in-out 0s infinite;
}

.c-MovieCard__defaultCover {
	color: var(--mew-default-color);
	text-align: center;
	width: var(--mew-movie-card-width);
	display: flex;
	position: relative;
	flex-direction: column;
	justify-content: space-around;
	background: var(--mew-menu-bg-color);

	> .c-MdiIcon {
		height: 96px;
	}

	.c-MovieCard__favouriteFlag {
		position: absolute;
		top: 0;
		right: 0;
	}
}
</style>
