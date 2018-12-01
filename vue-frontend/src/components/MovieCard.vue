<template>
    <router-link v-bind:to="`/movies/${movie.id}/view`">
        <div class="c-MovieCard">
          <div class="c-MovieCard__image" v-bind:style="'background-image: url(\'' + movie.thumbnail + '\')'"></div>
          <legend>{{movie.localTitle}}</legend>
        </div>
    </router-link>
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
    coverAlt() {
      return this.movie.localTitle + ' - Couverture2';
    }
  }
}
</script>

<style lang="less">
@c-MovieCard_width: 110px;

.c-MovieCard {
  flex: 1;
  padding: 2em;
  position: relative;

  &__image {
    background-size: cover;
    width: @c-MovieCard_width;
    height: 160px;
  }

  legend {
    color: white;
    width: @c-MovieCard_width;
    position: absolute;
    bottom: 20px;
    padding: 20px 4px 4px 4px;
    box-sizing: border-box;
    font-size: 80%;
    /* TODO: use color-thief for the gradient */
    background: linear-gradient(to bottom, rgba(90,90,90,0) 0%,rgba(90,90,90,255) 30px);
  }
}
</style>
