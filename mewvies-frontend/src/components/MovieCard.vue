<template>
	<router-link :to="`/movies/${movie.id}/view`" class="c-MovieCard">
		<div
			:class="`c-MovieCard__content ${coverUrl?'':'c-MovieCard__content--noCover'}`"
			:style="`background-color: ${coverColorOpaque}`"
		>
			<img v-if="coverUrl" :src="coverUrl + '?w=160'" alt="" @error="imageError" loading="lazy">
			<div v-if="!coverUrl" class="c-MovieCard__defaultCover">
				<MdiIcon :path="mdiMovieOpen" />
			</div>
			<div class="c-MovieCard__brokenImageReplacer" :style="`background: ${coverColorOpaque}; color: ${coverColorContrast}`">
				<MdiIcon :path="mdiImageBroken" />
			</div>
			<legend :style="'background: linear-gradient(to bottom, ' + coverColorTransparent + ' 0%, '
				+ coverColorOpaque + ' 40px ,' + coverColorOpaque + ' 80px);'"
			>{{ movie.localTitle }}</legend>
		</div>
	</router-link>
</template>

<script setup lang="ts">
import { contextRoot } from '@/myenv';
import { mdiImageBroken, mdiMovieOpen } from '@mdi/js';
import hexToRgba from 'hex-to-rgba';

function imageError(evt: Event) {
	if (evt.target && 'parentElement' in evt.target) {
		const parent = evt.target.parentElement as HTMLDivElement
		parent.classList.add('c-MovieCard__content--brokenImage')
	}
}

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

const coverColorContrast = computed(() => {
	if (props.movie.coverSignificantColor
			&& props.movie.coverDominantColor !== props.movie.coverSignificantColor) {
		return props.movie.coverSignificantColor
	}
	return 'white'
})

const coverColorTransparent = computed(() => {
	if (!props.movie.coverDominantColor) {
		return 'rgba(128, 128, 128, 0)'
	}
	return hexToRgba(props.movie.coverDominantColor, 0)
})
</script>

<style lang="scss">
// TODO: rework styling to use larger cards in a more modern fashion and use
// https://github.com/IthavinduU/color-contrast-checker
.c-MovieCard {
	--mew-movie-card-width: 160px;
	display: flex;
}

.c-MovieCard__content {
	flex: 1;
	padding: 2em 1em;
	padding: 0;
	margin: 2em 1em;
	position: relative;
	min-width: var(--mew-movie-card-width);

	&--noCover {
		display: flex;
	}

	.c-MovieCard__defaultCover {
		color: #999;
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

	legend {
		color: white;
		width: var(--mew-movie-card-width);
		position: absolute;
		bottom: 20px;
		bottom: 0;
		padding: 40px 4px 4px 4px;
		box-sizing: border-box;
		font-size: 90%;
		text-shadow:
			-1px -1px 0 #444,
			1px -1px 0 #444,
			-1px 1px 0 #444,
			1px 1px 0 #444;
	}
}

.c-MovieCard__content--brokenImage {
	display: flex;
	flex-direction: column;
}

.c-MovieCard__brokenImageReplacer {
	display: none;

	.c-MovieCard__content--brokenImage & {
		display: flex;
		flex-direction: column;
		justify-content: space-around;
		color: white;
		height: 100%;

		.c-MdiIcon {
			height: 64px;
		}
	}
}


@media screen and (max-width: 450px) {
	.c-MovieCard__content {
		padding: 1.5em 0.75em;
	}
}
</style>
