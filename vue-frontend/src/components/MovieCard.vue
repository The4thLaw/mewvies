<template>
    
    <div>
        <img v-bind:src="movie.thumbnail" v-bind:alt="movie.localTitle + ' - Couverture'">
        {{movie.localTitle}}
    </div>
</template>

<script>
export default {
  name: 'MovieCard',
  props: {
    msg: String,
    movie: Object
  }
}
</script>