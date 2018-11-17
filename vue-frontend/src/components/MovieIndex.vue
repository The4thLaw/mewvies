<template>
    <!-- TODO: refactor this page to use a sub-page, in order to be able to reuse the filters when going from the textual to image index -->
    <div>
        <div class="c-MovieIndex__actions">
            <span v-on:click="showFilters =! showFilters">Afficher / Masquer les filtres</span>
        </div>
        <div class="c-MovieIndex__filters" v-if="showFilters">
            <div class="c-MovieIndex__filter">
                Titre:
                <input type="text" v-model="filters.title">
            </div>
            <div class="c-MovieIndex__filter">
                Année:
                <input type="number" v-model="filters.year">
            </div>
            <div class="c-MovieIndex__filter">
                Durée: entre
                <input type="number" v-model="filters.minDuration">
                et
                <input type="number" v-model="filters.maxDuration">
                minutes
            </div>
            <div class="c-MovieIndex__filter">
                <label for="filters-subs">
                    <input type="checkbox" id="filter-subs-any" v-model="filters.subtitled">
                    Sous-titré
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
                            !(movie.localTitle.search(new RegExp(this.filters.title, 'i')) >= 0 ||
                            movie.originalTitle.search(new RegExp(this.filters.title, 'i')) >= 0 )) {
                        return false;
                    }
                    if (this.filters.minDuration && this.filters.minDuration > movie.duration) {
                        return false; 
                    }
                    if (this.filters.maxDuration && this.filters.maxDuration < movie.duration) {
                        return false; 
                    }
                    if (this.filters.year && this.filters.year != movie.year) {
                        return false;
                    }
                    if (this.filters.subtitled && !movie.subtitled) {
                        return false;
                    }
                    return true;
                })
            },
        })
    },

    beforeMount() {
        this.$store.dispatch('loadMovies');
    },

    data() {
        return {
            showFilters: true,

            filters: {
                title: '',
                year: '',
                minDuration: '',
                maxDuration: '',
                subtitled: false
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
}

.c-MovieIndex__text-list ul {
    list-style-type: none;
    text-align: left;
}
</style>