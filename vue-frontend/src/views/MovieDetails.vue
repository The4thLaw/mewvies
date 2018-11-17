<template>
    <div class="v-MovieDetails">
        <div class="v-MovieDetails__field">
            <label>Titre</label>
            <div class="v-MovieDetails__input">
                <input v-model="movie.localTitle">
            </div>
        </div>

        <div class="v-MovieDetails__links">
            <router-link class="v-MoviesDetails__prevLink" v-if="hasPrevious" v-bind:to="`/movies/${movie.id - 1}`">Précédent</router-link>
            <router-link class="v-MoviesDetails__nextLink" v-if="hasNext" v-bind:to="`/movies/${movie.id + 1}`">Suivant</router-link>
        </div>
    </div>
</template>

<script>
export default {
    name: 'MovieDetails',

    data() {
        return {
            movie: null,
            hasPrevious: false,
            hasNext: false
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
    
    methods: {
        fetchData () {
            const id = parseInt(this.$route.params.id);
            this.movie = this.$store.state.indexedMovies[id];
            // TODO: this is not great, as it relies on IDs being continuous
            this.hasPrevious = !!this.$store.state.indexedMovies[(id - 1).toString()];
            this.hasNext = !!this.$store.state.indexedMovies[(id + 1).toString()];
        }
    }
}
</script>

<style lang="less">
.v-MovieDetails {
    text-align: left;

    &__input {
        input {
            border: 1px solid transparent;
            font-size: 100%;
            width: 100%;

            &:focus {
                border-color: #eee;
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
