<template>
	<div>
		<b-button
			class="c-MovieIndex__filterBtn" type="is-primary" icon-left="filter"
			@click="showFilters = true"
		>
			{{ $t('filter.filter.button') }}
		</b-button>
		<!--<b-modal v-model="showFilters" custom-class="c-MovieIndex__filterModal">-->
            <div class="card c-MovieIndex__filterCard">
                <div class="card-content">
                    <div class="content">
						<b-field :label="$t('field.movie.localTitle')">
							<b-input v-model="filters.title" />
						</b-field>
						<div class="c-MovieIndex__fieldGroup">
							<span class="label">
								{{ $t('field.movie.duration') }}: {{ $t('field.movie.duration.filter.between') }}
							</span>
							<b-numberinput v-model="filters.minDuration" />
							<span class="label">{{ $t('field.movie.duration.filter.and') }}</span>
							<b-numberinput v-model="filters.maxDuration" />
							<span class="label">{{ $t('field.movie.duration.filter.minutes') }}</span>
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
						<b-button type="is-primary is-light" @click="resetFilters">
							{{ $t('filter.reset.button') }}
						</b-button>
                    </div>
                </div>
            </div>
        <!--</b-modal>-->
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
// TODO: style the filter dialog
import { useMovieFilters } from '@/stores/filters'
import { useHead } from '@unhead/vue'
import { useInfiniteScroll } from '@vueuse/core'
import { storeToRefs } from 'pinia'
import { useI18n } from 'vue-i18n'

const { t } = useI18n()

const props = defineProps<{
	type: 'image' | 'text'
}>()

useHead({
	title: t(props.type === 'image' ? 'nav.top.images' : 'nav.top.text')
})

const showFilters = ref(false)
const movieFilters = useMovieFilters()
const { filters, filteredMovieList } = storeToRefs(movieFilters)
const { resetFilters } = movieFilters

const ITEMS_PER_PAGE = 10
const scrollable = ref(document.getElementById('main'))
const infinitePage = ref([] as Movie[])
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
			canLoadMore: () => infinitePage.value.length < filteredMovieList.value.length
		}
	)

	watch(filteredMovieList, () => {
		infinitePage.value = []
		reset()
	})
}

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
	gap: 1em;

	input[type='number'] {
		width: 6em;
	}
}

// TODO: remove this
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
