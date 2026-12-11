<template>
	<div>
		<b-button
			class="c-MovieIndex__filterBtn" type="is-primary" icon-left="filter"
			@click="showFilters = true"
		>
			{{ $t('filter.filter.button') }}
		</b-button>
		<b-modal v-model="showFilters" custom-class="c-MovieIndex__filterModal">
            <div class="card c-MovieIndex__filterCard">
                <div class="card-content">
                    <div class="content">
						<b-field :label="$t('field.movie.localTitle')" label-for="filters-title">
							<b-input v-model="filters.title" id="filters-title" />
						</b-field>
						<b-field :label="$t('field.movie.groupingName')" label-for="filters-groupingName">
							<b-select v-model="filters.groupingName" id="filters-groupingName">
								<option value=""></option>
								<option v-for="g in movieStore.groupings" :key="g" :value="g">
									{{ g }}
								</option>
							</b-select>
						</b-field>
						<b-field :label="$t('field.movie.duration')">
							<div class="c-MovieIndex__fieldGroup">
								<span class="label">{{ $t('field.movie.duration.filter.between') }}</span>
								<b-numberinput
									v-model="filters.minDuration"
									:aria-label="$t('field.movie.duration.filter.min')"
								/>
								<span class="label">{{ $t('field.movie.duration.filter.and') }}</span>
								<b-numberinput
									v-model="filters.maxDuration"
									:aria-label="$t('field.movie.duration.filter.max')"
								/>
								<span class="label">{{ $t('field.movie.duration.filter.minutes') }}</span>
							</div>
						</b-field>
						<b-field :label="$t('field.movie.year')">
							<div class="c-MovieIndex__fieldGroup">
								<span class="label">{{ $t('field.movie.year.filter.between') }}</span>
								<b-numberinput
									v-model="filters.minYear"
									:arial-label="$t('field.movie.year.filter.min')"
								/>
								<span class="label">{{ $t('field.movie.year.filter.and') }}</span>
								<b-numberinput
									v-model="filters.maxYear"
									:arial-label="$t('field.movie.year.filter.max')"
								/>
							</div>
						</b-field>
						<b-field :label="$t('field.movie.medium')">
							<b-checkbox v-model="filters.mediumBD">Blu-Ray</b-checkbox>
							<b-checkbox v-model="filters.mediumDVD">DVD</b-checkbox>
							<b-checkbox v-model="filters.mediumDVDRip">DVD Rip</b-checkbox>
							<b-checkbox v-model="filters.mediumFile">{{ $t('field.movie.medium.value.AVI') }}</b-checkbox>
						</b-field>
						<b-field :label="$t('field.movie.type')">
							<b-radio v-model="filters.movieType" name="movieType" native-value="MOVIE">
								{{ $t('field.movie.type.movie') }}
							</b-radio>
							<b-radio v-model="filters.movieType" name="movieType" native-value="TV">
								{{ $t('field.movie.type.tv') }}
							</b-radio>
							<b-radio v-model="filters.movieType" name="movieType" native-value="">
								{{ $t('field.movie.type.all') }}
							</b-radio>
						</b-field>
						<b-field :label="$t('field.movie.various')">
							<b-checkbox v-model="filters.subtitled">{{ $t('field.movie.versions.value.subtitled') }}</b-checkbox>
							<b-checkbox v-model="filters.notViewed">{{ $t('field.movie.viewed.negate') }}</b-checkbox>
							<b-checkbox v-model="filters.favourite">{{ $t('field.movie.favourite') }}</b-checkbox>
						</b-field>
						<div class="c-MovieIndex__actions">
							<b-button type="is-primary" @click="showFilters = false">
								{{ $t('filter.apply.button') }}
							</b-button>
							<b-button type="is-primary is-light" @click="resetFilters">
								{{ $t('filter.reset.button') }}
							</b-button>
						</div>
                    </div>
                </div>
            </div>
        </b-modal>
		<template v-if="!ui.loading">
			<div v-if="type === 'image'" class="c-MovieIndex__card-list">
				<MovieCard v-for="movie in infinitePage" :key="movie.id" :movie="movie" />
				<div v-if="canLoadMore" class="c-MovieCard c-MovieCard--skeleton"></div>
			</div>
			<div v-if="type === 'text'" class="c-MovieIndex__text-list">
				<ul>
					<MovieListItem v-for="movie in filteredMovieList" :key="movie.id" :movie="movie" />
				</ul>
			</div>
			<div class="c-MovieIndex__count">{{ $t('index.numMatches', [filteredMovieList.length]) }}</div>
		</template>
	</div>
</template>

<script setup lang="ts">
import { useMovieFilters } from '@/stores/filters'
import { useMovieStore } from '@/stores/movies'
import { useUiStore } from '@/stores/ui'
import { useHead } from '@unhead/vue'
import { useInfiniteScroll } from '@vueuse/core'
import { storeToRefs } from 'pinia'
import { useI18n } from 'vue-i18n'
import { useRoute } from 'vue-router'

const { t } = useI18n()

const props = defineProps<{
	type: 'image' | 'text'
}>()

useHead({
	title: t(props.type === 'image' ? 'nav.top.images' : 'nav.top.text')
})

const movieStore = useMovieStore()
const showFilters = ref(false)
const movieFilters = useMovieFilters()
const ui = useUiStore()
const { filters, filteredMovieList } = storeToRefs(movieFilters)
const { resetFilters } = movieFilters
const route = useRoute()

const ITEMS_PER_PAGE = 10
const infinitePage = ref([] as Movie[])
// TODO: reset infinite on page change (covers -> scroll -> text -> covers)
const canLoadMore = computed(() => infinitePage.value.length < filteredMovieList.value.length)

onMounted(() => {
	const scrollable = ref(document.getElementById('main'))

	if (props.type === 'image') {
		const { reset } = useInfiniteScroll(scrollable,
			() => {
				const toAdd: Movie[] = filteredMovieList.value.slice(infinitePage.value.length, infinitePage.value.length + ITEMS_PER_PAGE)
				if (toAdd?.length) {
					infinitePage.value.push(...toAdd)
				}
			},
			{
				distance: 600, // Must be greater than the height of a card
				canLoadMore: () => canLoadMore.value
			}
		)

		watch(filteredMovieList, () => {
			infinitePage.value = []
			reset()
		})

		watch(route, () => {
			infinitePage.value = []
			reset()
		})
	}
})

</script>


<style lang="scss">
.c-MovieIndex__filterBtn {
	position: fixed;
	bottom: 1em;
	right: 1em
}

@media screen and (max-width: 450px) {
	.c-MovieIndex__filterBtn {
		bottom: 4em;
		position: absolute;
	}
}

.c-MovieIndex__filterModal {
	.modal-content {
		margin: 1em;
		width: auto;
		max-width: 640px;
	}
}

.c-MovieIndex__filterCard {
	.b-numberinput.field.is-grouped {
		display: inline-flex;
	}
}

.c-MovieIndex__fieldGroup {
	display: flex;
	align-items: center;
	flex-wrap: wrap;
	gap: 1em;
}

.c-MovieIndex__actions {
	display: flex;
	justify-content: space-around;
	margin-top: 2em;
}

.c-MovieIndex__card-list {
	display: grid;
	grid-template-columns: repeat(auto-fill, 200px);
	gap: 2rem;
	justify-content: space-around;

	@media screen and (max-width: 451px) {
		gap: 1.5rem;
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
	display: block;
	padding: .25em 3em;
	border-radius: 5px;
	margin: 2em auto;
	max-width: max-content;
}
</style>
