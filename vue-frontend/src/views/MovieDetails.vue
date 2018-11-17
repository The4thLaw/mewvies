<template>
    <div class="v-MovieDetails">
        <div class="v-MovieDetails__field">
            <label>Titre</label>
            <div class="v-MovieDetails__input">
                <input v-model="movie.localTitle">
            </div>
        </div>
    </div>
</template>

<script>
export default {
    name: 'MovieDetails',

    data: {
        movie: null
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
            this.movie = this.$store.state.indexedMovies[this.$route.params.id];
        }
    }
}
</script>

<style lang="less">
.v-MovieDetails {
    text-align: left;

    &__input {
        input {
            border: 0;
            font-size: 100%;
        }
    }
}
</style>
