<template>
	<svg class="c-MdiIcon" role="presentation" viewBox="0 0 24 24" :data-iconName="icon">
		<path :d="svgPath"></path>
	</svg>
</template>

<script setup lang="ts">
import {
	mdiAlert, mdiAutorenew,
	mdiCalendarToday, mdiChevronLeft, mdiChevronRight, mdiCloseCircle, mdiCogs, mdiDotsVertical, mdiExport,
	mdiFile, mdiFilter, mdiImport, mdiInformation, mdiMinus, mdiPlus, mdiStar
} from '@mdi/js'

const props = defineProps<{
	path?: string
	icon?: string | string[]
}>()

const normalizedIconName = computed(() => {
	if (!props.icon) {
		return undefined
	}
	if (!Array.isArray(props.icon)) {
		return props.icon
	}
	return props.icon.filter(i => !!i).at(0)
})

const icons: Record<string, string> = {
	'alert': mdiAlert,
	'autorenew': mdiAutorenew,
	'calendar-today': mdiCalendarToday,
	'chevron-left': mdiChevronLeft,
	'chevron-right': mdiChevronRight,
	'close-circle': mdiCloseCircle,
	'cogs': mdiCogs,
	'dots-vertical': mdiDotsVertical,
	'export': mdiExport,
	'file': mdiFile,
	'filter': mdiFilter,
	'import': mdiImport,
	'information': mdiInformation,
	'minus': mdiMinus,
	'plus': mdiPlus,
	'star': mdiStar
}


const svgPath = computed(() => {
	if (props.path) {
		return props.path
	}

	const detectedPath = icons[normalizedIconName.value ?? 'N/A']
	if (!detectedPath) {
		console.warn(`MdiIcon: unknown icon '${normalizedIconName.value}'`)
	}
	return detectedPath
})
</script>

<style lang="scss">
.c-MdiIcon {
	height: 32px;
	aspect-ratio: 1;

	path {
		fill: currentColor;
	}

	.datepicker & {
		height: 24px;
		color: var(--mew-default-color);
	}

	.dropdown-item &, .dropdown-menu .has-link & {
		height: 22px;
	}
}
</style>
