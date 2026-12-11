<template>
	<div class="c-DarkModeSwitch">
		<MdiIcon :path="mdiBrightness5" />
		<b-switch v-model="isSelectedDark" size="is-small" :aria-label="$t('manage.settings.colorMode')"/>
		<MdiIcon :path="mdiBrightness2" />
	</div>
</template>

<script setup lang="ts">
import { useSettingsStore } from '@/stores/settings'
import { mdiBrightness2, mdiBrightness5 } from '@mdi/js'
import { usePreferredDark } from '@vueuse/core'

const settingsStore = useSettingsStore()
const isPrefDark = usePreferredDark()
const isSelectedDark = ref(true)

function setSelectedDark() {
	isSelectedDark.value = settingsStore.settings.colorMode === 'dark'
		|| settingsStore.settings.colorMode === 'auto' && isPrefDark.value
}
setSelectedDark()
watch(isPrefDark, setSelectedDark)
watch(() => settingsStore.settings.colorMode, setSelectedDark)
watch(isSelectedDark, (isDark) => {
	if ((isDark && isPrefDark.value) || (!isDark && !isPrefDark.value)) {
		settingsStore.settings.colorMode = 'auto'
	} else {
		settingsStore.settings.colorMode = isDark ? 'dark' : 'light'
	}
})
</script>

<style lang="scss">
.c-DarkModeSwitch {
	margin-bottom: 1em;
	display: flex;
	justify-content: center;
	gap: .5em;

	.switch {
		margin-inline-end: 0;
		input[type="checkbox"]:checked + .check {
			background: var(--bulma-switch-background-color);
		}
	}

	.c-MdiIcon {
		height: 24px;
	}
}
</style>
