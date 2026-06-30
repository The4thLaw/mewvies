<template>
	<div>
		<MovieIndex type="image" />
	</div>
</template>

<script setup lang="ts">
import MovieIndex from '@/components/MovieIndex.vue';
import { useHead } from '@unhead/vue';
import { useI18n } from 'vue-i18n';

const { t } = useI18n()
useHead({
	title: t('nav.top.images')
})
</script>
