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
		<div v-if="type === 'image'" class="c-MovieIndex__card-list" ref="cardList">
			<MovieCard v-for="movie in data" :key="movie.id" :movie="movie" />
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
import { useInfiniteScroll, useScroll } from '@vueuse/core'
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

//const data = filteredMovieList

/*
const ITEMS_PER_PAGE = 10
const infinitePage = ref([] as Movie[])
const isLastPage = computed(() => infinitePage.value.length >= filteredMovieList.value.length)

const lastItem = ref<HTMLElement|undefined>(undefined)
const lastItemVisibility = useElementVisibility(lastItem)
async function checkVisibility() {
	await nextTick()
	if (lastItemVisibility.value) {
		console.log('Last item is visible', {isLastPage: isLastPage.value, el: lastItem.value})
		if (isLastPage.value) {
			console.log('On last page')
		} else {
			console.log('Loading next page')
			infinitePage.value.push(...filteredMovieList.value.slice(infinitePage.value.length, infinitePage.value.length + ITEMS_PER_PAGE))
			initLastItemVisibility()
		}
	} else {
		console.log('Last item is not visible', {isLastPage: isLastPage.value, el: lastItem.value})
	}
}
watch(lastItemVisibility, checkVisibility)

const cardList = useTemplateRef('cardList')

async function initLastItemVisibility() {
	await nextTick()
	console.log('initLastItemVisibility', {cardList: cardList.value})
	lastItem.value = cardList.value?.querySelector(':scope .c-MovieCard:last-of-type') ?? undefined
	console.log('Initialized visibility check on ', {el: lastItem.value, html: lastItem.value?.innerHTML})
	await nextTick()
	checkVisibility()
}

function initPagination() {
	console.log('initPagination')
	infinitePage.value = filteredMovieList.value.slice(0, ITEMS_PER_PAGE)
	initLastItemVisibility()
}
initPagination()
watch(filteredMovieList, initPagination)
*/


// TODO: useScroll only works with a container that doesn't have an auto height. Fix our layout to allow it
// Maybe just make the body scrollable with an explicit height? Or the <main> ?
const cardList = useTemplateRef('cardList')
const scroll = useScroll(cardList)

const data = ref([] as Movie[])

const { reset } = useInfiniteScroll(
  cardList
,
  () => {
    // load more
	const foo: Movie[] = filteredMovieList.value.slice(data.value.length, data.value.length+10)
	    const { scrollHeight, clientHeight } = document.documentElement
		console.log({
			scrollHeight, clientHeight
		})

console.log(JSON.parse(JSON.stringify({bottom: scroll.arrivedState.bottom})))
	if (foo?.length){
	console.log('Adding ', foo, scroll)
   data.value.push(...foo)
   } else {
	console.log('not adding')
   }
  },

  {
    distance : 1000,
    canLoadMore: () => data.value.length < filteredMovieList.value.length
  }
)

//const last = computed(() => filteredMovieList.value[filteredMovieList.value.length-1])
//const vis = useElementVisibility(last)
</script>


<style lang="scss">
.c-MovieIndex__card-list {
	max-height: 50vh;
	border: 1px solid red;
	overflow: auto;
}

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
	display: flex;
	flex-wrap: wrap;
	align-items: stretch;
	justify-content: space-around;
	align-items: start;

	@media screen and (min-width: 451px) {
		// To counterbalance the space-around stacking with the menu margin
		margin-left: -1em;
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
