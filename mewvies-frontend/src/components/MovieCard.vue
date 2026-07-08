<template>
	<router-link :to="`/movies/${movie.id}/view`" class="c-MovieCardNG">
		<div
			v-if="coverUrl"
			:style="`background-color: ${coverColorOpaque}; background-image: image-set(url(${coverUrl}?w=200) 1x, url(${coverUrl}?w=400) 2x)`"
			class="c-MovieCardNG__cover"
		>
		</div>
		<div v-else class="c-MovieCard__defaultCover">
				<MdiIcon :path="mdiMovieOpen" />
		</div>
		<legend
			:style="`color: ${movie.backdropSignificantColor}`"
		>
			<span class="c-MovieCard__title">{{ movie.localTitle }}</span>
			<span v-if="movie.year" class="c-MovieCard__year">{{ movie.year }}</span>
		</legend>
	</router-link>
</template>

<script setup lang="ts">
import { contextRoot } from '@/myenv'
import { mdiMovieOpen } from '@mdi/js'
import hexToRgba from 'hex-to-rgba'

const props = defineProps < {
	movie: Movie
} > ()

const coverUrl = computed(() => {
	if (!props.movie.coverUrl) {
		return null
	}
	return (contextRoot === '/' ? '' : contextRoot) + props.movie.coverUrl
})

const coverColorOpaque = computed(() => {
	if (!props.movie.coverDominantColor) {
		return 'rgba(128, 128, 128, 1)'
	}
	return hexToRgba(props.movie.coverDominantColor, 1)
})
</script>

<style lang="scss">
// TODO: use https://github.com/IthavinduU/color-contrast-checker
a.c-MovieCardNG:hover {
	text-decoration: none;
}

.c-MovieCardNG {
	--mew-movie-card-width: 200px;
	--mew-movie-card-radius: 10px;

	width: var(--mew-movie-card-width);
	border-radius: var(--mew-movie-card-radius);
	box-shadow: 0px 4px 6px -1px rgba(0, 0, 0, 0.1);
	overflow: hidden;
	margin: 2em 1em;
	display: flex;
	flex-direction: column;

	@media screen and (max-width: 450px) {
		margin: 1em;
	}

	> div {
		width: 100%;
		aspect-ratio: 2/3;
		background-size: cover;
		background-position: 50% 50%;
	}

	legend {
		border: 1px solid #ddd;
		border-top: 0;
		border-bottom-left-radius: var(--mew-movie-card-radius);
		border-bottom-right-radius: var(--mew-movie-card-radius);
		background: white;
		width: 100%;
		padding: .5em .75em;
		text-align: left;
		color: var(--mew-text-color);
		font-size: 90%;
		flex: 1;

		> span {
			display: block;
		}

		.c-MovieCard__title {
			font-weight: bold;
		}

		.c-MovieCard__year {
			margin-top: .75em;
			font-size: 85%;
		}
	}
}

.c-MovieCard__defaultCover {
	color: var(--mew-default-color);
	text-align: center;
	width: var(--mew-movie-card-width);
	//padding-bottom: 2em;
	display: flex;
	flex-direction: column;
	justify-content: space-around;
	background: #eee;

	.c-MdiIcon {
		height: 96px;
	}
}
</style>
