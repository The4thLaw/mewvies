<template>
	<div class="c-WatcherAvatar" :class="{'c-WatcherAvatar__link': !!to}">
		<router-link v-if="to" :to="to"
		>
			<template v-if="data === '+'">+</template>
			<div v-else v-html="avatarSvg" />
		</router-link>
		<template v-else>
			<template v-if="data === '+'">+</template>
			<div v-else v-html="avatarSvg" />
		</template>
	</div>
</template>

<script setup lang="ts">
import { Avatar, Style } from '@dicebear/core'
import botttsNeutral from '@dicebear/styles/bottts-neutral.json'
import clay from '@dicebear/styles/clay.json'
import critters from '@dicebear/styles/critters.json'
import sprouts from '@dicebear/styles/sprouts.json'
import type { RouteLocationRaw } from 'vue-router'

const props = defineProps<{
	data: string
	to?: RouteLocationRaw
}>()

const styles: Record<string, unknown> = {
	'bottts-neutral': botttsNeutral,
	clay,
	critters,
	sprouts
}

const avatarStyleName = computed(() => props.data === '+' ? undefined : props.data.split(':')[0])
const avatarSeed = computed(() => props.data === '+' ? undefined : props.data.split(':')[1])

const avatarStyleObject = computed(() => avatarStyleName.value ? new Style(styles[avatarStyleName.value]) : undefined)
const avatarObject = computed(() => avatarStyleName.value ? new Avatar(avatarStyleObject.value, {
  seed: avatarSeed.value,
  borderRadius: 50,
  translateY: avatarStyleName.value === 'clay' ? -6 : 0,
  scale: avatarStyleName.value === 'clay' || avatarStyleName.value === 'bottts-neutral' ? 0.9 : 1
}) : undefined)
const avatarSvg = computed(() => avatarObject.value?.toString())
</script>

<style lang="scss">
.c-WatcherAvatar {
	font-size: 10rem;
	height: 12rem;
	width: 12rem;
	border-radius: 6rem;
	line-height: 10.5rem;
	text-align: center;
	background: var(--mew-menu-bg-color);

	&__link {
		cursor: pointer;
	}

	&:hover {
		color: var(--mew-default-color);
	}

	a, a:hover {
		text-decoration: none;
		color: inherit;
	}
}
</style>
