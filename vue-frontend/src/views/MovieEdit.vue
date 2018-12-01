<template>
    <div class="v-MovieEdit">
        <form @submit.prevent="saveMovie">
            <div class="v-MovieEdit__field">
                <label>Rechercher sur TMDB</label>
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
                <label>Titre</label>
                <div class="v-MovieEdit__input">
                    <input v-model="movie.localTitle">
                </div>
            </div>
    
            <div class="v-MovieEdit__field">
                <label>Titre original</label>
                <div class="v-MovieEdit__input">
                    <input v-model="movie.originalTitle">
                </div>
            </div>
    
            <div class="v-MovieEdit__field">
                <label>Durée (minutes)</label>
                <div class="v-MovieEdit__input">
                    <input type="number" v-model="movie.duration">
                </div>
            </div>
    
            <div class="v-MovieEdit__field">
                <label>Année</label>
                <div class="v-MovieEdit__input">
                    <input type="number" v-model="movie.year">
                </div>
            </div>
    
            <div class="v-MovieEdit__field">
                <label>Medium</label>
                <div class="v-MovieEdit__input">
                    <select v-model="movie.medium">
                        <option value="Blu-Ray">Blu-Ray</option>
                        <option value="DVD">DVD</option>
                        <option value="DVD Rip">DVD Rip</option>
                        <option value="AVI">AVI</option>
                    </select>
                </div>
            </div>
    
            <div class="v-MovieEdit__field">
                <label>Versions</label>
                <div class="v-MovieEdit__input">
                    <ul>
                        <li><label><input type="checkbox" v-model="movie.originalVersion">VO</label></li>
                        <li><label><input type="checkbox" v-model="movie.translated">VF</label></li>
                        <li><label><input type="checkbox" v-model="movie.subtitled">Sous-titré</label></li>
                    </ul>
                </div>
            </div>

            <input type="submit" value="Enregistrer">
        </form>
    </div>
</template>

<script>
import axios from 'axios'
import {debounce} from 'lodash'

export default {
    name: 'MovieEdit',

    data() {
        return {
            movie: {},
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
            axios.get('http://localhost:3000/movies/' + id).then(response => {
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
                console.log(m);

                this.movie.tmdbid = m.id;
                this.movie.localTitle = m.title;
                this.movie.originalTitle = m.original_title;
                this.movie.duration = m.runtime;
                this.movie.year = m.release_date.substr(0, 4);

                // Reset the search
                document.getElementById('searchInput').value = '';
                this.tmdbSearchResults = null;
            });
        },

        saveMovie() {
            alert('saving');
            alert(JSON.stringify(this.movie))
            if (this.movie.id) {
                axios.put('http://localhost:3000/movies/' + this.movie.id, this.movie).then(response => {
                    this.$router.push({ path: `/movies/${this.movie.id}/view` });
                });
            } else {
                axios.post('http://localhost:3000/movies/', this.movie).then(response => {
                    const id = response.data.id;
                    this.$router.push({ path: `/movies/${id}/view` });
                });
            }

            return false;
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

             &[type='checkbox'] {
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
