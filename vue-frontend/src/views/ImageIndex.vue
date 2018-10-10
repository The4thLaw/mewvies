<template>
    <div class="image-card-list">
        <MovieCard v-for="movie in movies" v-bind:key="movie.id" :movie="movie"/>
    </div>
</template>

<script>
import MovieCard from '@/components/MovieCard.vue'

export default {
    components: {
        MovieCard
    },
    data() {
        return {
            movies: [
                {
                    id: 1,
                    localTitle: '007: Casino Royale',
                    originalTitle: 'Casino Royale',
                    year: 2006,
                    duration: 135,
                    medium: 'Blu-Ray',
                    originalVersion: true,
                    translated: true,
                    subtitle: true,
                    thumbnail: 'http://www.the4thlaw.org/movies/img/covers/thumbs/1.jpg',
                    cover: 'http://www.the4thlaw.org/movies/img/covers/1.jpg'
                },
                {
                    id: 2,
                    localTitle: '007: Meurs un autre jour',
                    originalTitle: '007: Die Another Day',
                    year: 2002,
                    duration: 134,
                    medium: 'AVI',
                    originalVersion: false,
                    translated: true,
                    subtitle: false,
                    thumbnail: 'http://www.the4thlaw.org/movies/img/covers/thumbs/2.jpg',
                    cover: 'http://www.the4thlaw.org/movies/img/covers/2.jpg'
                },
            ]
        }
    }
}
</script>
