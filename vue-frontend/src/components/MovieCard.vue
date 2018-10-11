<template>
    
    <div class="c-MovieCard">
        <img v-bind:src="movie.thumbnail" v-bind:alt="coverAlt">
        <legend>{{movie.localTitle}}</legend>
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

<style lang="less">
.c-MovieCard {
  flex: 1;
  padding: 2em;
}
</style>
