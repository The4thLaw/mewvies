<template>
	<div class="c-WatcherAvatar" :class="{
		'c-WatcherAvatar__link': !!to || clickable,
		'c-WatcherAvatar__medium': size === 'medium',
		'c-WatcherAvatar__small': size === 'small'
	}">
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

const props = withDefaults(defineProps<{
	data?: string
	clickable?: boolean
	to?: RouteLocationRaw,
	size?: 'small' | 'medium' | 'large'
}>(), {
	data: undefined,
	clickable: false,
	to: undefined,
	size: 'large'
})

const styles: Record<string, unknown> = {
	'bottts-neutral': botttsNeutral,
	clay,
	critters,
	sprouts
}

const avatarStyleName = computed(() => !props.data || props.data === '+' ? undefined : props.data.split(':')[0])
const avatarSeed = computed(() => !props.data || props.data === '+' ? undefined : props.data.split(':')[1])

const avatarStyleObject = computed(() => avatarStyleName.value ? new Style(styles[avatarStyleName.value]) : undefined)
const avatarObject = computed(() => avatarStyleName.value ? new Avatar(avatarStyleObject.value!, {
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
	aspect-ratio: 1/1;
	border-radius: 6rem;
	line-height: 10.5rem;
	text-align: center;
	background: var(--mew-menu-bg-color);
	overflow: hidden;

	&__link {
		cursor: pointer;
	}

	&:hover {
		color: var(--mew-default-color);
	}

	a, a:hover {
		text-decoration: none !important;
		color: inherit;
	}

	&__medium {
		height: 3rem;
		line-height: 3rem;
		font-size: 3rem;
	}

	&__small {
		height: 2rem;
		line-height: 2rem;
		font-size: 2rem;
	}
}
</style>
