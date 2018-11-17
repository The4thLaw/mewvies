<template>
    <div class="v-MovieEdit">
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
    </div>
</template>

<script>
export default {
    name: 'MovieEdit',

    data() {
        return {
            movie: null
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
                width: 10em;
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
