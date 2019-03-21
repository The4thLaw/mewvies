<template>
    <div>
        <div class="c-MovieIndex__actions">
            <span v-on:click="showFilters =! showFilters">Afficher / Masquer les filtres</span>
        </div>
        <div class="c-MovieIndex__filters" v-if="showFilters">
            <div class="c-MovieIndex__filter">
                {{ $t('field.movie.localTitle') }}:
                <input type="text" v-model="filters.title">
            </div>
            <div class="c-MovieIndex__filter">
                {{ $t('field.movie.duration') }}: {{ $t('field.movie.duration.filter.between') }}
                <input type="number" v-model="filters.minDuration">
                {{ $t('field.movie.duration.filter.and') }}
                <input type="number" v-model="filters.maxDuration">
                {{ $t('field.movie.duration.filter.minutes') }}
            </div>
            <div class="c-MovieIndex__filter">
                {{ $t('field.movie.medium') }}:
                <label><input type="checkbox" v-model="filters.mediumBD">Blu-Ray</label>
                <label><input type="checkbox" v-model="filters.mediumDVD">DVD</label>
                <label><input type="checkbox" v-model="filters.mediumDVDRip">DVD Rip</label>
                <label><input type="checkbox" v-model="filters.mediumAVI">AVI</label>
            </div>
            <div class="c-MovieIndex__filter">
                <label for="filters-subs">
                    <input type="checkbox" id="filter-subs" v-model="filters.subtitled">
                    {{ $t('field.movie.versions.value.subtitled') }}
                </label>
                <label for="filters-viewed">
                    <input type="checkbox" id="filter-viewed" v-model="filters.viewed">
                    {{ $t('field.movie.viewed.negate') }}
                </label>
            </div>
            <!-- TODO: Add filters for type, remove for year -->
        </div>
        <div class="c-MovieIndex__card-list" v-if="type === 'image'">
            <MovieCard v-for="movie in filteredMovieList" v-bind:key="movie.id" v-bind:movie="movie" />
        </div>
        <div class="c-MovieIndex__text-list" v-if="type === 'text'">
            <ul>
                <MovieListItem v-for="movie in filteredMovieList" v-bind:key="movie.id" v-bind:movie="movie" />
            </ul>
        </div>
        <div class="c-MovieIndex__count">{{ $t('index.numMatches', [filteredMovieList.length]) }}</div>
    </div>
</template>

<script>
import MovieCard from '@/components/MovieCard.vue'
import MovieListItem from '@/components/MovieListItem.vue'
import {mapState} from 'vuex'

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
                return ['image', 'text'].indexOf(value) !== -1;
            }
        }
    },

    computed: {
        availableMedia() {
            let media = [];
            if (this.filters.mediumBD) media.push('Blu-Ray');
            if (this.filters.mediumDVD) media.push('DVD');
            if (this.filters.mediumDVDRip) media.push('DVD Rip');
            if (this.filters.mediumAVI) media.push('AVI');
            return media;
        },

        // See https://vuex.vuejs.org/guide/state.html#object-spread-operator
        ...mapState({
            movies: state => state.movies,

            filteredMovieList(state) {
                if (!state.movies) {
                    // Can happen the first time, before the store is initialized.
                    // Vuex will take care of re-running this method when the store is updated
                    return [];
                }
                // TODO: sort this list on the client side?
                // TODO: eventually, use the indexed movies to generate a new array, in order not
                // to keep two versions of the same data?
                return state.movies.filter(movie => {
                    if (this.filters.title &&
                            !((movie.localTitle && movie.localTitle.search(new RegExp(this.filters.title, 'i')) >= 0) ||
                            (movie.originalTitle && movie.originalTitle.search(new RegExp(this.filters.title, 'i')) >= 0 ))) {
                        return false;
                    }
                    if (this.filters.minDuration && this.filters.minDuration > movie.duration) {
                        return false; 
                    }
                    if (this.filters.maxDuration && this.filters.maxDuration < movie.duration) {
                        return false; 
                    }
                    if (this.filters.subtitled && !movie.subtitled) {
                        return false;
                    }
                    if (this.filters.viewed && movie.viewed) {
                        return false;
                    }
                    if (!this.availableMedia.includes(movie.medium)) {
                        return false;
                    }
                    return true;
                })
            },
        })
    },

    beforeMount() {
        // TODO: add a button to force reload from the server
        this.$store.dispatch('loadMoviesIfUnset');
    },

    data() {
        return {
            showFilters: true,

            filters: {
                title: '',
                minDuration: '',
                maxDuration: '',
                subtitled: false,
                viewed: false,
                mediumBD: true,
                mediumDVD: true,
                mediumDVDRip: false,
                mediumAVI: false
            }
        }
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
    // To counterbalance the space-around stacking with the menu margin
    margin-left: -2em;
}

.c-MovieIndex__text-list ul {
    list-style-type: none;
    text-align: left;
    padding-left: 0;
}
</style>