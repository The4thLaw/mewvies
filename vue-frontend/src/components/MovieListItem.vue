<template>
    <li class="c-MovieListItem">
        <router-link v-bind:to="`/movies/${movie.id}/view`">
            <span class="c-MovieListItem__title">{{movie.localTitle}}</span>
        </router-link>
        <span class="c-MovieListItem__details" v-if="movie.year || movie.duration > 0">
            ({{movie.year}}<template v-if="movie.year && movie.duration">, </template><template v-if="movie.duration">{{humanDuration}}</template>)
        </span>
    </li>
</template>

<script>
export default {
    name: 'MovieCard',
    props: {
        movie: {
            type: Object,
            required: true
        }
    },
    computed: {
        humanDuration() {
            const d = this.movie.duration;
            const hours = Math.floor(d / 60);
            const minutes = (d % 60);
            return this.$t('field.movie.duration.value.hm', {hours: hours, minutes: minutes});
        }
    }
}
</script>

<style lang="less">
.c-MovieListItem__details {
    font-size: 80%;
    margin-left: 0.5em;
}
</style>
