<template>
	<div>
		<div class="c-MovieIndex__actions">
			<span @click="showFilters =! showFilters">Afficher / Masquer les filtres</span>
		</div>
		<transition name="slideIn">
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
					<label for="filters-subs">
						<input id="filter-subs" v-model="filters.subtitled" type="checkbox">
						{{ $t('field.movie.versions.value.subtitled') }}
					</label>
					<label for="filters-viewed">
						<input id="filter-viewed" v-model="filters.viewed" type="checkbox">
						{{ $t('field.movie.viewed.negate') }}
					</label>
				</div>
			</div>
		</transition>
		<div v-if="type === 'image'" class="c-MovieIndex__card-list">
			<MovieCard v-for="movie in filteredMovieList" :key="movie.id" :movie="movie" />
		</div>
		<div v-if="type === 'text'" class="c-MovieIndex__text-list">
			<ul>
				<MovieListItem v-for="movie in filteredMovieList" :key="movie.id" :movie="movie" />
			</ul>
		</div>
		<div class="c-MovieIndex__count">{{ $t('index.numMatches', [filteredMovieList.length]) }}</div>
	</div>
</template>

<script>
import MovieCard from '@/components/MovieCard.vue'
import MovieListItem from '@/components/MovieListItem.vue'
import { mapState } from 'vuex'

export default {
	name: 'MovieIndex',
	components: {
		MovieCard,
		MovieListItem
	},
	props: {
		type: {
			type: String,
			required: true,
			validator(value) {
				return ['image', 'text'].indexOf(value) !== -1
			}
		}
	},

	data() {
		return {
			showFilters: false,

			filters: {
				title: '',
				minDuration: '',
				maxDuration: '',
				minYear: '',
				maxYear: '',
				subtitled: false,
				viewed: false,
				mediumBD: true,
				mediumDVD: true,
				mediumDVDRip: false,
				mediumAVI: false,
				movieType: ''
			}
		}
	},

	computed: {
		availableMedia() {
			let media = []
			if (this.filters.mediumBD) media.push('Blu-Ray')
			if (this.filters.mediumDVD) media.push('DVD')
			if (this.filters.mediumDVDRip) media.push('DVD Rip')
			if (this.filters.mediumAVI) media.push('AVI')
			return media
		},

		availableTypes() {
			let types = []
			if (this.filters.movieType === '' || this.filters.movieType === 'MOVIE') {
				types.push('MOVIE')
			}
			if (this.filters.movieType === '' || this.filters.movieType === 'TV') {
				types.push('TV')
			}
			return types
		},

		// See https://vuex.vuejs.org/guide/state.html#object-spread-operator
		...mapState({
			movies: state => state.movies,

			filteredMovieList(state) {
				if (!state.movies) {
					// Can happen the first time, before the store is initialized.
					// Vuex will take care of re-running this method when the store is updated
					return []
				}
				// TODO: sort this list on the client side?
				// TODO: eventually, use the indexed movies to generate a new array, in order not
				// to keep two versions of the same data?
				return state.movies.filter(movie => {
					if (this.filters.title &&
							!((movie.localTitle && movie.localTitle.search(new RegExp(this.filters.title, 'i')) >= 0) ||
							(movie.originalTitle && movie.originalTitle.search(new RegExp(this.filters.title, 'i')) >= 0))) {
						return false
					}
					if (this.filters.minDuration && this.filters.minDuration > movie.duration) {
						return false
					}
					if (this.filters.maxDuration && this.filters.maxDuration < movie.duration) {
						return false
					}
					if (this.filters.minYear && this.filters.minYear > movie.year) {
						return false
					}
					if (this.filters.maxYear && this.filters.maxYear < movie.year) {
						return false
					}
					if (this.filters.subtitled && !movie.subtitled) {
						return false
					}
					if (this.filters.viewed && movie.viewed) {
						return false
					}
					if (!this.availableMedia.includes(movie.medium)) {
						return false
					}
					if (!this.availableTypes.includes(movie.type)) {
						return false
					}
					return true
				})
			}
		})
	},

	beforeMount() {
		// TODO: add a button to force reload from the server
		this.$store.dispatch('loadMoviesIfUnset')
	}
}
</script>

<style lang="less">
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
</style>
