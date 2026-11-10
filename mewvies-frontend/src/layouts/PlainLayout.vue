<template>
	<div id="l-PlainLayout">
		<main id="main">
			<slot />
			<b-loading v-model="ui.loading">
				<MewviesLogo />
			</b-loading>
		</main>
	</div>
</template>

<script setup lang="ts">
import MewviesLogo from '@/assets/img/logo.svg'
import { useUiStore } from '@/stores/ui'
import { useHead } from '@unhead/vue'

const ui = useUiStore()

useHead({
	titleTemplate: (title) => !title ? 'Mewvies' : `${title} – Mewvies`
})
</script>

