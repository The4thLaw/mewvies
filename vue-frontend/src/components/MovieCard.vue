<template>
	<router-link :to="`/movies/${movie.id}/view`">
		<div class="c-MovieCard">
			<img v-if="coverUrl" :src="coverUrl + '?w=160'" :alt="coverAlt" loading="lazy">
			<div v-if="!coverUrl" class="c-MovieCard__defaultCover">
				<font-awesome-icon icon="film" />
			</div>
			<legend
				:style="'background: linear-gradient(to bottom, ' + coverColorTransparent + ' 0%, '
				+ coverColorOpaque + ' 20px ,' + coverColorOpaque + ' 40px);'"
			>{{ movie.localTitle }}</legend>
		</div>
	</router-link>
</template>

<script>
import { contextRoot } from '@/myenv';
import hexToRgba from 'hex-to-rgba';

export default {
	name: 'MovieCard',
	props: {
		movie: {
			type: Object,
			required: true
		}
	},
	computed: {
		coverUrl() {
			if (!this.movie.coverUrl) {
				return undefined
			}
			return (contextRoot === '/' ? '' : contextRoot) + this.movie.coverUrl
		},
		coverColorOpaque() {
			if (!this.movie.coverDominantColor) {
				return 'rgba(128, 128, 128, 1)'
			}
			return hexToRgba(this.movie.coverDominantColor, 1)
		},
		coverColorTransparent() {
			if (!this.movie.coverDominantColor) {
				return 'rgba(128, 128, 128, 0)'
			}
			return hexToRgba(this.movie.coverDominantColor, 0)
		},
		coverAlt() {
			return this.movie.localTitle
		}
	}
}
</script>

<style lang="less">
@c-MovieCard_width: 160px;

.c-MovieCard {
	flex: 1;
	padding: 2em 1em;
	position: relative;

	&__defaultCover {
		color: #999;
		font-size: 500%;
		text-align: center;
		width: @c-MovieCard_width;
		padding-bottom: 0.5em;
	}

	legend {
		color: white;
		width: @c-MovieCard_width;

		/* TODO: figure out why a negative margin doesn't work */
		position: absolute;
		bottom: 20px;
		padding: 20px 4px 4px 4px;
		box-sizing: border-box;
		font-size: 90%;
		text-shadow:
			-1px -1px 0 #444,
			1px -1px 0 #444,
			-1px 1px 0 #444,
			1px 1px 0 #444;
	}
}

@media screen and (max-width: 450px) {
	.c-MovieCard {
		padding: 1.5em 0.75em;
	}
}
</style>
