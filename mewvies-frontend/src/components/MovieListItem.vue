<template>
	<li class="c-MovieListItem">
		<router-link :to="`/movies/${movie.id}/view`">
			<span class="c-MovieListItem__title">{{ movie.localTitle }}</span>
		</router-link>
		<span v-if="movie.year || movie.duration > 0" class="c-MovieListItem__details">
			({{ movie.year }}<template v-if="movie.year && movie.duration">, </template>
			<template v-if="movie.duration">{{ humanDuration }}</template>)
		</span>
	</li>
</template>

<script setup lang="ts">
import { minutesToHM } from '@/helpers/time'


const props = defineProps<{
	movie: Movie
}>()

const humanDuration = computed(() => minutesToHM(props.movie.duration))
</script>

<style lang="scss">
.c-MovieListItem__details {
	font-size: 80%;
	margin-left: 0.5em;
}
</style>
