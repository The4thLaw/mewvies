<template>
    <router-link v-bind:to="`/movies/${movie.id}/view`">
        <div class="c-MovieCard">
          <img :src="movie.coverUrl + '?w=160'" :alt="coverAlt">
          <legend
            :style="'background: linear-gradient(to bottom, ' + coverColorTransparent + ' 0%, ' + coverColorOpaque + ' 20px ,' + coverColorOpaque + ' 40px);'"
          >{{movie.localTitle}}</legend>
        </div>
    </router-link>
</template>

<script>
import hexToRgba from 'hex-to-rgba';

export default {
  name: 'MovieCard',
  props: {
    movie: {
      type: Object,
      required: true
    }
  },
  computed: {
    coverColorOpaque() {
      return hexToRgba(this.movie.coverDominantColor, '1');
    },
    coverColorTransparent() {
      return hexToRgba(this.movie.coverDominantColor, '0');
    },
    coverAlt() {
      return this.movie.localTitle;
    }
  }
}
</script>

<style lang="less">
@c-MovieCard_width: 160px;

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
    /* TODO: figure out why a negative image doesn't work */
    position: absolute;
    bottom: 20px;
    padding: 20px 4px 4px 4px;
    box-sizing: border-box;
    font-size: 90%;
    text-shadow:
      -1px -1px 0 #444,  
      1px -1px 0 #444,
      -1px 1px 0 #444,
      1px 1px 0 #444;
  }
}
</style>
