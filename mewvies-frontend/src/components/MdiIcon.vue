<template>
	<svg class="c-MdiIcon" role="presentation" viewBox="0 0 24 24">
		<path :d="path"></path>
	</svg>
</template>

<script setup lang="ts">
defineProps<{
	path: string
}>()
</script>

<style lang="scss">
.c-MdiIcon {
	height: 32px;
	aspect-ratio: 1;

	path {
		fill: currentColor;
	}
}
</style>
