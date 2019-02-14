<template>
    <router-link v-bind:to="`/movies/${movie.id}/view`">
        <div class="c-MovieCard">
          <img :src="coverUrl + '?w=160'" :alt="coverAlt" v-if="coverUrl">
          <div class="c-MovieCard__defaultCover" v-if="!coverUrl">
            <font-awesome-icon icon="film" />
          </div>
          <legend
            :style="'background: linear-gradient(to bottom, ' + coverColorTransparent + ' 0%, ' + coverColorOpaque + ' 20px ,' + coverColorOpaque + ' 40px);'"
          >{{movie.localTitle}}</legend>
        </div>
    </router-link>
</template>

<script>
import hexToRgba from 'hex-to-rgba';
import { contextRoot } from '@/myenv';

export default {
  name: 'MovieCard',
  props: {
    movie: {
      type: Object,
      required: true
    }
  },
  computed: {
    coverUrl() {
        if (!this.movie.coverUrl) {
            return null;
        }
        return (contextRoot === '/' ? '' : contextRoot) + this.movie.coverUrl;
    },
    coverColorOpaque() {
      if (!this.movie.coverDominantColor) {
        return 'rgba(128, 128, 128, 1)'
      }
      return hexToRgba(this.movie.coverDominantColor, '1');
    },
    coverColorTransparent() {
      if (!this.movie.coverDominantColor) {
        return 'rgba(128, 128, 128, 0)'
      }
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

  &__defaultCover {
    color: #999;
    font-size: 500%;
    text-align: center;
    width: @c-MovieCard_width;
    padding-bottom: 0.5em;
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
