<template>
    <li class="c-MovieListItem">
        <span class="c-MovieListItem__title">{{movie.localTitle}}</span>
        <span class="c-MovieListItem__details">({{movie.year}}, {{humanDuration}})</span>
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
           
            var d = this.movie.duration;
            return Math.floor(d / 60) + 'h' + (d % 60) + 'm';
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
