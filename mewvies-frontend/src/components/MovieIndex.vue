<template>
	<div ref="a">
		<div class="c-MovieIndex__actions">
			<span @click="showFilters = !showFilters">Afficher / Masquer les filtres</span>
		</div>
		<transition name="slideIn">
			<!-- TODO: style the filters -->
			<div v-if="showFilters" class="c-MovieIndex__filters">
				<div class="c-MovieIndex__filter">
					{{ $t('field.movie.localTitle') }}:
					<input v-model="filters.title" type="text">
				</div>
				<div class="c-MovieIndex__filter">
					{{ $t('field.movie.duration') }}: {{ $t('field.movie.duration.filter.between') }}
					<input v-model="filters.minDuration" type="number">
					{{ $t('field.movie.duration.filter.and') }}
					<input v-model="filters.maxDuration" type="number">
					{{ $t('field.movie.duration.filter.minutes') }}
				</div>
				<div class="c-MovieIndex__filter">
					{{ $t('field.movie.year') }}: {{ $t('field.movie.year.filter.between') }}
					<input v-model="filters.minYear" type="number">
					{{ $t('field.movie.year.filter.and') }}
					<input v-model="filters.maxYear" type="number">
				</div>
				<div class="c-MovieIndex__filter">
					{{ $t('field.movie.medium') }}:
					<label><input v-model="filters.mediumBD" type="checkbox">Blu-Ray</label>
					<label><input v-model="filters.mediumDVD" type="checkbox">DVD</label>
					<label><input v-model="filters.mediumDVDRip" type="checkbox">DVD Rip</label>
					<label><input v-model="filters.mediumAVI" type="checkbox">AVI</label>
				</div>
				<div class="c-MovieIndex__filter">
					{{ $t('field.movie.type') }}:
					<label>
						<input v-model="filters.movieType" type="radio" value="MOVIE">
						{{ $t('field.movie.type.movie') }}
					</label>
					<label>
						<input v-model="filters.movieType" type="radio" value="TV">
						{{ $t('field.movie.type.tv') }}
					</label>
					<label>
						<input v-model="filters.movieType" type="radio" value="">
						{{ $t('field.movie.type.all') }}
					</label>
				</div>
				<div class="c-MovieIndex__filter">
					<label>
						<input v-model="filters.subtitled" type="checkbox">
						{{ $t('field.movie.versions.value.subtitled') }}
					</label>
					<label>
						<input v-model="filters.viewed" type="checkbox">
						{{ $t('field.movie.viewed.negate') }}
					</label>
				</div>
			</div>
		</transition>
		<div v-if="type === 'image'" class="c-MovieIndex__card-list">
			<MovieCard v-for="movie in infinitePage" :key="movie.id" :movie="movie" />
		</div>
		<div v-if="type === 'text'" class="c-MovieIndex__text-list">
			<ul>
				<MovieListItem v-for="movie in filteredMovieList" :key="movie.id" :movie="movie" />
			</ul>
		</div>
		<div class="c-MovieIndex__count">{{ $t('index.numMatches', [filteredMovieList.length]) }}</div>
	</div>
</template>

<script setup lang="ts">
// TODO: style the filters
import { useMovieStore } from '@/stores/movies'
import { useHead } from '@unhead/vue'
import { useInfiniteScroll } from '@vueuse/core'
import { useI18n } from 'vue-i18n'

const { t } = useI18n()

const props = defineProps<{
	type: 'image' | 'text'
}>()

useHead({
	title: t(props.type === 'image' ? 'nav.top.images' : 'nav.top.text')
})

const showFilters = ref(false)

interface Filters {
	title: string
	minDuration?: number,
	maxDuration?: number,
	minYear?: number,
	maxYear?: number,
	subtitled: boolean,
	viewed: boolean,
	mediumBD: boolean,
	mediumDVD: boolean,
	mediumDVDRip: boolean,
	mediumAVI: boolean,
	movieType: string
}

const filters = ref<Filters>({
	title: '',
	minDuration: undefined,
	maxDuration: undefined,
	minYear: undefined,
	maxYear: undefined,
	subtitled: false,
	viewed: false,
	mediumBD: true,
	mediumDVD: true,
	mediumDVDRip: false,
	mediumAVI: false,
	movieType: ''
})

const availableMedia = computed(() => {
	const media = []
	if (filters.value.mediumBD) media.push('Blu-Ray')
	if (filters.value.mediumDVD) media.push('DVD')
	if (filters.value.mediumDVDRip) media.push('DVD Rip')
	if (filters.value.mediumAVI) media.push('AVI')
	return media
})

const availableTypes = computed(() => {
	const types = []
	if (filters.value.movieType === '' || filters.value.movieType === 'MOVIE') {
		types.push('MOVIE')
	}
	if (filters.value.movieType === '' || filters.value.movieType === 'TV') {
		types.push('TV')
	}
	return types
})

const movieStore = useMovieStore()

const filteredMovieList = computed(() => movieStore.movieList.filter(movie => {
	if (filters.value.title &&
		!((movie.localTitle && movie.localTitle.search(new RegExp(filters.value.title, 'i')) >= 0) ||
			(movie.originalTitle && movie.originalTitle.search(new RegExp(filters.value.title, 'i')) >= 0))) {
		return false
	}
	if (filters.value.minDuration && filters.value.minDuration > movie.duration) {
		return false
	}
	if (filters.value.maxDuration && filters.value.maxDuration < movie.duration) {
		return false
	}
	if (filters.value.minYear && filters.value.minYear > movie.year) {
		return false
	}
	if (filters.value.maxYear && filters.value.maxYear < movie.year) {
		return false
	}
	if (filters.value.subtitled && !movie.subtitled) {
		return false
	}
	if (filters.value.viewed && movie.viewed) {
		return false
	}
	if (!availableMedia.value.includes(movie.medium)) {
		return false
	}
	if (!availableTypes.value.includes(movie.type)) {
		return false
	}
	return true
}))

const ITEMS_PER_PAGE = 10
const scrollable = ref(document.getElementById('main'))
const infinitePage = ref([] as Movie[])
const { reset } = useInfiniteScroll(scrollable,
	() => {
		const toAdd: Movie[] = filteredMovieList.value.slice(infinitePage.value.length, infinitePage.value.length + ITEMS_PER_PAGE)
		if (toAdd?.length) {
			infinitePage.value.push(...toAdd)
		}
	},
	{
		distance: 300,
		canLoadMore: () => infinitePage.value.length < filteredMovieList.value.length
	}
)

watch(filteredMovieList, () => {
	infinitePage.value = []
	reset()
})

</script>


<style lang="scss">
.c-MovieIndex__filter {
	input[type='number'] {
		width: 6em;
	}
}

.c-MovieIndex__actions {
	span {
		cursor: pointer;
	}
}

.c-MovieIndex__card-list {
	display: grid;
	grid-template-columns: repeat(auto-fill, 200px);
	grid-gap: 3rem;
	justify-content: space-around;

	@media screen and (min-width: 451px) {
		grid-gap: 1.5rem;
	}
}

.c-MovieIndex__text-list ul {
	list-style-type: none;
	text-align: left;
	padding-left: 0;
}

.c-MovieIndex__count {
	background: var(--mew-menu-bg-color);
	color: var(--mew-menu-fg-color);
	display: inline-block;
	padding: .25em 3em;
	border-radius: 5px;
}
</style>
