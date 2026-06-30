<template>
	<div>
		<MovieIndex type="image" />
	</div>
</template>

<script>
// TODO: get rid of this and pass props to the component from the router?
import MovieIndex from '@/components/MovieIndex.vue';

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
