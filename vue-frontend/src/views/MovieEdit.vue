<template>
    <div class="v-MovieEdit">
        <form @submit.prevent="saveMovie">
            <div class="v-MovieEdit__field">
                <label>{{ $t('actions.searchTMDB') }}</label>
                <div class="v-MovieEdit__input">
                    <input id="searchInput" @input="searchTMDB">
                </div>
                <ul class="v-MovieEdit__searchResults" v-if="tmdbSearchResults">
                    <li v-for="(searchResult, index) in tmdbSearchResults" :key="searchResult.id"
                            :data-movie_id="searchResult.id" :data-movie_index="index"
                            @click="selectMovie">
                        {{searchResult.title}}
                        <span class="v-MovieEdit__resultYear" v-if="searchResult.release_date">({{searchResult.release_date.substr(0, 4)}})</span>
                    </li>
                </ul>
            </div>
            <div class="v-MovieEdit__field">
                <label>{{ $t('field.movie.localTitle') }}</label>
                <div class="v-MovieEdit__input">
                    <input v-model="movie.localTitle" required>
                </div>
            </div>
    
            <div class="v-MovieEdit__field">
                <label>{{ $t('field.movie.originalTitle') }}</label>
                <div class="v-MovieEdit__input">
                    <input v-model="movie.originalTitle" required>
                </div>
            </div>
    
            <div class="v-MovieEdit__field">
                <label>{{ $t('field.movie.duration.edit') }}</label>
                <div class="v-MovieEdit__input">
                    <input type="number" v-model="movie.duration">
                </div>
            </div>
    
            <div class="v-MovieEdit__field">
                <label>{{ $t('field.movie.year') }}</label>
                <div class="v-MovieEdit__input">
                    <input type="number" v-model="movie.year">
                </div>
            </div>
    
            <div class="v-MovieEdit__field">
                <label>{{ $t('field.movie.medium') }}</label>
                <div class="v-MovieEdit__input">
                    <select v-model="movie.medium" required>
                        <option value="Blu-Ray">Blu-Ray</option>
                        <option value="DVD">DVD</option>
                        <option value="DVD Rip">DVD Rip</option>
                        <option value="AVI">AVI</option>
                    </select>
                </div>
            </div>
    
            <div class="v-MovieEdit__field">
                <label>{{ $t('field.movie.versions') }}</label>
                <div class="v-MovieEdit__input">
                    <ul>
                        <li><label><input type="checkbox" v-model="movie.originalVersion">{{ $t('field.movie.versions.value.original') }}</label></li>
                        <li><label><input type="checkbox" v-model="movie.translated">{{ $t('field.movie.versions.value.translated') }}</label></li>
                        <li><label><input type="checkbox" v-model="movie.subtitled">{{ $t('field.movie.versions.value.subtitled') }}</label></li>
                    </ul>
                </div>
            </div>

            <div class="v-MovieEdit__field">
                <div class="v-MovieEdit__input">
                    <label><input type="checkbox" v-model="movie.viewed">{{ $t('field.movie.viewed') }}</label>
                </div>
            </div>

            <div class="v-MovieEdit__field">
                <label>{{ $t('field.movie.comment') }}</label>
                <div class="v-MovieEdit__input">
                    <input v-model="movie.comment">
                </div>
            </div>

            <div class="v-MovieEdit__field">
                <label>{{ $t('field.movie.loanedTo') }}</label>
                <div class="v-MovieEdit__input">
                    <input v-model="movie.loanedTo">
                </div>
            </div>

            <div class="v-MovieEdit__field">
                <label>{{ $t('field.movie.loanDate') }}</label>
                <div class="v-MovieEdit__input">
                    <input type="date" v-model="movie.loanDate">
                </div>
            </div>

            <input type="submit" :value="$t('button.movie.save')">
        </form>
    </div>
</template>

<script>
import axios from 'axios'
import {debounce} from 'lodash'
import {apiRoot} from '@/myenv'

export default {
    name: 'MovieEdit',

    data() {
        return {
            movie: {
                medium: 'Blu-Ray',
                originalVersion: true,
                translated: true,
                subtitled: true
            },
            tmdbSearchResults: null
        }
    },

    created () {
        const self = this;

        // fetch the data when the view is created and the data is
        // already being observed
        this.fetchData()

        // See https://stackoverflow.com/a/49780382/109813
        this.searchTMDB = debounce((e) => {
            if (!e.target.value || e.target.value.length <= 3) {
                console.log('Value too short to search for');
                this.tmdbSearchResults = null;
                return;
            }
            
            axios.get(process.env.VUE_APP_TMDB_API_URL + "search/movie", {
                params: {
                    api_key: process.env.VUE_APP_TMDB_API_KEY,
                    language: process.env.VUE_APP_TMDB_LANGUAGE,
                    query: e.target.value
                }
            }).then(response => {
                self.tmdbSearchResults = response.data.results;
            });

        }, 500);
    },

    watch: {
        // call again the method if the route changes
        '$route': 'fetchData'
    },
    
    methods: {
        fetchData() {
            const id = parseInt(this.$route.params.id);
            if (!id) {
                // We're dealing with a new item, nothing to fetch
                return;
            }
            axios.get(apiRoot + 'movies/' + id).then(response => {
                this.movie = response.data;
            })
        },

        selectMovie(e) {
            let tmdbid = e.target.dataset.movie_id;

            // Re-fetch detailed data
            axios.get(process.env.VUE_APP_TMDB_API_URL + "movie/" + tmdbid, {
                params: {
                    api_key: process.env.VUE_APP_TMDB_API_KEY,
                    language: process.env.VUE_APP_TMDB_LANGUAGE
                }
            }).then(response => {
                const m = response.data;
                // console.log(m);

                this.movie.tmdbID = m.id;
                this.movie.localTitle = m.title;
                this.movie.originalTitle = m.original_title;
                this.movie.duration = m.runtime;
                this.movie.year = m.release_date.substr(0, 4);
                // TODO: we should get images and list them using https://developers.themoviedb.org/3/movies/get-movie-images
                // The user would choose the one he wants
                this.movie.coverUrl = 'https://image.tmdb.org/t/p/original' + m.poster_path;
                this.movie.backdropUrl = 'https://image.tmdb.org/t/p/original' + m.backdrop_path;

                // Reset the search
                document.getElementById('searchInput').value = '';
                this.tmdbSearchResults = null;
            });
        },

        saveMovie() {
            this.$store.dispatch('saveMovie', this.movie).then(id => {
                this.$router.push({ path: `/movies/${id}/view` });
            })
        }
    }
}
</script>

<style lang="less">
.v-MovieEdit {
    text-align: left;

    &__input {
        input {
            font-size: 100%;
            width: 100%;

            &[type='number'] {
                width: 8em;
            }

            &[type='checkbox'], &[type='date'] {
                width: initial;
            }
        }
    }

    &__links {
        display: flex;

        > * {
            flex: 1;
        }

        .v-MoviesDetails__nextLink {
            text-align: right;
        }
    }
}
</style>
