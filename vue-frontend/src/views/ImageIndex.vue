<template>
	<div>
		<MovieIndex type="image" />
	</div>
</template>

<script>
import MovieIndex from '@/components/MovieIndex.vue'

export default {
	name: 'ImageIndex',

	metaInfo() {
		return {
			title: this.$t('nav.top.images')
		}
	},

	components: {
		MovieIndex
	}
}
</script>
