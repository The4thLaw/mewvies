<template>
    <div>
        <div class="v-MovieDetails">
            <figure>
                <a :href="coverUrl" v-if="coverUrl">
                    <img v-bind:src="coverUrl + '?w=300'"/>
                </a>
                <div class="v-MovieDetails__defaultCover" v-if="!coverUrl">
                    <font-awesome-icon icon="film" />
                </div>
            </figure>

            <div id="v-MovieDetails__backdropWrapper">
                <div id="v-MovieDetails__backdrop"
                    :style="'background-image: url(' + backdropUrl + ')'"
                    v-if="backdropUrl">
            </div>
            </div>

            <section>
                <h1 class="v-MovieDetails__title">{{movie.localTitle}}</h1>
                <h2 class="v-MovieDetails__details" v-if="movie.type === 'MOVIE' && (actualYear || movie.duration > 0)">
                    ({{actualYear}}<template v-if="actualYear && movie.duration">, </template><template v-if="movie.duration">{{humanDuration}}</template>)
                </h2>
                <h2 class="v-MovieDetails__details" v-if="movie.type === 'TV' && (actualYear || (tmdbData.number_of_episodes && tmdbData.number_of_seasons))">
                    ({{actualYear}}<template v-if="actualYear && (tmdbData.number_of_episodes && tmdbData.number_of_seasons)">, </template>
                    <template v-if="tmdbData.number_of_episodes && tmdbData.number_of_seasons">{{ $t('field.movie.episodesAndSeasons', {ep: tmdbData.number_of_episodes, se: tmdbData.number_of_seasons}) }}</template>)
                </h2>
                
                <blockquote v-if="tmdbData.tagline">{{tmdbData.tagline}}</blockquote>

                <div class="v-MovieDetails__field">
                    <label>{{ $t('field.movie.originalTitle') }}</label>
                    <div class="v-MovieDetails__value">{{movie.originalTitle}}</div>
                </div>
        
                <div class="v-MovieDetails__field">
                    <label>{{ $t('field.movie.medium') }}</label>
                    <div class="v-MovieDetails__value">{{movie.medium}}</div>
                </div>
        
                <div class="v-MovieDetails__field" v-if="versions">
                    <label>{{ $t('field.movie.versions') }}</label>
                    <div class="v-MovieDetails__value">{{versions}}</div>
                </div>
        
                <div class="v-MovieDetails__field">
                    <label>{{ $t('field.movie.viewed') }}</label>
                    <div class="v-MovieDetails__value">
                        <span v-if="movie.viewed">{{ $t('field.movie.viewed.value.true') }}</span>
                        <span v-if="!movie.viewed">{{ $t('field.movie.viewed.value.false') }}</span>
                    </div>
                </div>

                <div class="v-MovieDetails__field" v-if="movie.comment">
                    <label>{{ $t('field.movie.comment') }}</label>
                    <div class="v-MovieDetails__value">{{movie.comment}}</div>
                </div>
        
                <div class="v-MovieDetails__field" v-if="movie.loanedTo && movie.loanDate">
                    <label>{{ $t('field.movie.loan') }}</label>
                    <div class="v-MovieDetails__value">
                        {{ $t('field.movie.loan.value', { loanedTo: movie.loanedTo, loanDate: movie.loanDate })}}
                    </div>
                </div>

                <div class="v-MovieDetails__field" v-if="directors.length > 0">
                    <label>{{ $t('field.movie.directing') }}</label>
                    <div class="v-MovieDetails__value">
                        <span v-for="(director, index) in directors" :key="index">
                            {{ director.name }}<template v-if="index != directors.length - 1">, </template>
                        </span>
                    </div>
                </div>

                <div class="v-MovieDetails__field" v-if="topCast.length > 0">
                    <label>{{ $t('field.movie.actors') }}</label>
                    <div class="v-MovieDetails__value">
                        <span v-for="(actor, index) in topCast" :key="index">
                            {{ actor.name }}<template v-if="actor.character"> ({{ actor.character }})</template><template v-if="index != topCast.length - 1">, </template>
                        </span>
                    </div>
                </div>

                <div class="v-MovieDetails__field" v-if="tmdbData.overview">
                    <label>{{ $t('field.movie.overview') }}</label>
                    <div class="v-MovieDetails__value">
                        {{tmdbData.overview}}
                    </div>
                </div>
            </section>
        </div>
        <div class="v-MovieDetails__navigation">
            <!--<div class="v-MovieDetails__previousLink">
                <router-link v-if="hasPrevious" :to="`/movies/${movie.id - 1}/view`" :title="$t('button.nav.previous')"><font-awesome-icon icon="arrow-left" /></router-link>
            </div>-->
            <div class="v-MovieDetails__buttons">
                <router-link v-bind:to="`/movies/${movie.id}/edit`" :title="$t('button.movie.edit')"><font-awesome-icon icon="edit" /></router-link>
                <span class="v-MovieDetails__deleteLink" @click="deleteMovie" :title="$t('button.movie.delete')"><font-awesome-icon icon="trash" /></span>
            </div>
            <!--<div class="v-MovieDetails__nextLink">
                <router-link v-if="hasNext" :to="`/movies/${movie.id + 1}/view`" :title="$t('button.nav.next')"><font-awesome-icon icon="arrow-right" /></router-link>
            </div>-->
        </div>
    </div>
</template>

<script>
import axios from 'axios'
import { minutesToHM } from '@/functions'
import { contextRoot } from '@/myenv';

// TODO: https://api.themoviedb.org/3/movie/555?api_key=516adf1e1567058f8ecbf30bf2eb9378&append_to_response=credits
export default {
    name: 'MovieDetails',

    data() {
        return {
            movie: {},
            tmdbData: {},
            hasPrevious: false,
            hasNext: false
        }
    },

    computed: {
        coverUrl() {
            if (!this.movie.coverUrl) {
                return null;
            }
            return (contextRoot === '/' ? '' : contextRoot) + this.movie.coverUrl;
        },

        backdropUrl() {
            if (!this.movie.backdropUrl) {
                return null;
            }
            return (contextRoot === '/' ? '' : contextRoot) + this.movie.backdropUrl;
        },

        actualYear() {
            if (this.movie.type === 'MOVIE' ||
                    typeof(this.tmdbData.first_air_date) === 'undefined') {
                return this.movie.year;
            }
            let range = this.tmdbData.first_air_date.substr(0, 4);
            if (this.tmdbData.last_air_date) {
                range += ' - ' + this.tmdbData.last_air_date.substr(0, 4);
            }
            return range;
        },

        humanDuration() {
            return minutesToHM(this.movie.duration, this);
        },

        versions() {
            const versions = [];
            if (this.movie.originalVersion) {
                versions.push(this.$t('field.movie.versions.value.original'));
                
                if (this.movie.subtitled) {
                    versions.push(this.$t('field.movie.versions.value.subtitled.alt'));
                }
            }
            if (this.movie.translated) {
                versions.push(this.$t('field.movie.versions.value.translated'));
            }
            return versions.join(", ");
        },

        topCast() {
            if (this.tmdbData.credits && this.tmdbData.credits.cast) {
                return this.tmdbData.credits.cast.slice(0, 5);
            }
            return [];
        },

        directors() {
            if (this.tmdbData.credits && this.tmdbData.credits.crew) {
                return this.tmdbData.credits.crew.filter(person => person.job === 'Director');
            }
            return [];
        }
    },

    created () {
        // fetch the data when the view is created and the data is
        // already being observed
        this.fetchData()
    },

    watch: {
        // call again the method if the route changes
        '$route': 'fetchData'
    },

    beforeRouteLeave (to, from, next) {
        // Clear the backdrop color
        document.querySelector('#app').style.removeProperty('--backdrop-color');
        next();
    },
    
    methods: {
        fetchData () {
            const id = parseInt(this.$route.params.id);
            this.$store.dispatch('loadMoviesIfUnset').then(() => {
                this.movie = this.$store.state.indexedMovies[id];

                this.loadFromTMDB();

                // TODO: this is not great, as it relies on IDs being continuous
                this.hasPrevious = !!this.$store.state.indexedMovies[(id - 1).toString()];
                this.hasNext = !!this.$store.state.indexedMovies[(id + 1).toString()];

                // Set backdrop color
                let backdropColor = this.movie.backdropSignificantColor;
                if (!backdropColor) {
                    // Use the cover color as fallback
                    backdropColor = this.movie.coverSignificantColor;
                }
                document.querySelector('#app').style.setProperty('--backdrop-color', backdropColor);
            });
        },

        loadFromTMDB () {
            this.tmdbData = {}
            if (!this.movie.tmdbID) {
                return;
            }
            // Re-fetch detailed data
            axios.get(process.env.VUE_APP_TMDB_API_URL + this.movie.type.toLowerCase() + "/" + this.movie.tmdbID, {
                params: {
                    api_key: process.env.VUE_APP_TMDB_API_KEY,
                    language: process.env.VUE_APP_TMDB_LANGUAGE,
                    append_to_response: 'credits'
                }
            }).then(response => {
                this.tmdbData = response.data;
            }).catch(response => {
                console.log(response);
            });
        },

        deleteMovie () {
            if (confirm('Supprimer ce film ?')) {
                this.$store.dispatch('deleteMovie', this.movie).then(() => {
                    this.$router.push({ path: `/` });
                }).catch((details) => {
                    console.error('Failed to delete the movie', details);
                    // Redirect anyway
                    this.$router.push({ path: `/` });
                })
            }
        }
    }
}
</script>

<style lang="less">
body {
    // To align the backdrop on the body
    position: relative;
}
/* This wrapper prevents scrolling even though the backdrop has negative positioning */
#v-MovieDetails__backdropWrapper {
    position: absolute;
    z-index: -2;
    top: 0;
    left: 0;
    bottom: 0;
    right: 0;
}
#v-MovieDetails__backdrop {
    position: absolute;
    z-index: -1;
    /* Aligning to -5px allows to get rid of the white blur at the edge: we crop it */
    top: -5px;
    left: -5px;
    bottom: -5px;
    right: -5px;
    background-size: cover;
    filter: blur(8px);
    opacity: 0.3;
}

.v-MovieDetails {
    text-align: left;
    display: flex;

    blockquote {
        font-style: italic;
        margin: 0 0 2em 0;
        padding: 0 0 0 1em;
        border-left: 3px solid var(--backdrop-color, #ddd);
    }

    figure {
        margin: 0;
        img {
            width: 300px; /* Allow the browser to reserve the space */
        }
    }

    &__defaultCover {
        color: #999;
        font-size: 500%;
    }

    section {
        flex: 1;
        padding-left: 2em;
    }

    &__title {
        margin: 0;
        padding: 0;
        font-size: 200%;
    }

    &__details {
        font-size: 80%;
        color: #333;
        font-weight: normal;
        margin: 0;
        padding: 0;
        margin-bottom: 2em;
    }

    &__field {
        margin-bottom: 1em;
        label {
            font-weight: bold;
        }
    }

    &__deleteLink {
        cursor: pointer;
    }

    &__navigation {
        margin-top: 1em;
        display: flex;
        font-size: 200%;
        
        a {
            color: inherit;
        }
        a:hover {
            text-decoration: none;
        }

        > * {
            flex: 1;
        }

        .v-MovieDetails__previousLink {
            text-align: left;
        }

        .v-MovieDetails__nextLink {
            text-align: right;
        }

        .v-MovieDetails__buttons :first-child {
            margin-right: 1em;
        }
    }
}
</style>
