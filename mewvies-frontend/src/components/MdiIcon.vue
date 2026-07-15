<template>
	<svg class="c-MdiIcon" role="presentation" viewBox="0 0 24 24">
		<path :d="svgPath"></path>
	</svg>
</template>

<script setup lang="ts">
import { mdiFilter, mdiMinus, mdiPlus } from '@mdi/js'

const props = defineProps<{
	path?: string
	icon?: string[]
}>()

const normalizedIconName = computed(() => {
	if (!props.icon) {
		return undefined
	}
	return props.icon.filter(i => !!i).at(0)
})

const svgPath = computed(() => {
	if (props.path) {
		return props.path
	}

	switch (normalizedIconName.value) {
		case 'filter':
			return mdiFilter
		case 'minus':
			return mdiMinus
		case 'plus':
			return mdiPlus
		default:
			console.warn(`MdiIcon: unknown icon '${normalizedIconName.value}'`)
	}

	return undefined
})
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
