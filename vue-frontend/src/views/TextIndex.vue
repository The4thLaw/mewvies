<template>
	<div>
		<MovieIndex type="text" />
	</div>
</template>

<script>
import MovieIndex from '@/components/MovieIndex.vue'

export default {
	name: 'TextIndex',

	metaInfo() {
		return {
			title: this.$t('nav.top.text')
		}
	},

	components: {
		MovieIndex
	}
}
</script>
