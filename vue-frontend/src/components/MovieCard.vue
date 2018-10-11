<template>
    
    <div>
        <img v-bind:src="movie.thumbnail" v-bind:alt="coverAlt">
        {{movie.localTitle}}
    </div>
</template>

<script>
export default {
  name: 'MovieCard',
  props: {
    msg: String,
    movie: Object
  },
  computed: {
    coverAlt() {
      return this.movie.localTitle + ' - Couverture2';
    }
  }
}
</script>