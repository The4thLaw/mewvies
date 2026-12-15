<template>
	<div id="c-App">
		<component :is="layout">
			<router-view />
		</component>
	</div>
</template>

<script setup lang="ts">
import DefaultLayout from '@/layouts/DefaultLayout.vue'
import { useWatcherStore } from '@/stores/watcher'
import { useHead } from '@unhead/vue'
import { usePreferredDark } from '@vueuse/core'
import { useRoute } from 'vue-router'

const watcherStore = useWatcherStore()

useHead({
	titleTemplate: (title) => !title ? 'Mewvies' : `${title} – Mewvies`,
	meta() {
		const uiMode = watcherStore.colorMode
		const dark = usePreferredDark()
		let theme = '#dddddd'
		if (uiMode === 'dark' || (uiMode === 'auto' && dark.value)) {
			theme = '#333333'
		}
		return [
			{
				name: 'theme-color',
				content: theme
			}
		]
	}
})

const route = useRoute()
const layout = computed(() => route.meta.layout ?? DefaultLayout)

</script>

<style lang="scss">
@font-face {
	font-family: 'Inter';
	font-style: normal;
	font-weight: 100 900;
	font-display: swap;
	src: url(/Inter-VariableFont_opsz,wght.ttf) format('TrueType');
}

@media (prefers-color-scheme: light) {
	html:not(.mew-prefers-light-mode, .mew-prefers-dark-mode) {
		--mew-default-color: hsl(258, 58%, 42%);
		--mew-default-color--variant: hsl(258, 58%, 55%);

		--mew-text-color: hsl(210, 29%, 24%);
		--mew-text-faded-color: hsl(210, 29%, 44%);
		--mew-background-color: #ececec;
		--mew-shadow-color: rgba(0, 0, 0, 0.1);

		--mew-menu-bg-color: #ddd;
		--mew-menu-fg-color: #222;

		--mew-card-background: #fff;
		--mew-card-border-color: #ddd;

		--bulma-primary-h: 258;
	}
}

@media (prefers-color-scheme: dark) {
	html:not(.mew-prefers-light-mode, .mew-prefers-dark-mode) {
		--mew-default-color: hsl(270, 60%, 51%);
		--mew-default-color--variant: hsl(258, 58%, 38%);

		--mew-text-color: hsl(211, 30%, 86%);
		--mew-text-faded-color: hsl(211, 10%, 66%);
		--mew-background-color: #141414;
		--mew-shadow-color: rgba(0, 0, 0, 0.5);

		--mew-menu-bg-color: #333;
		--mew-menu-fg-color: #ddd;

		--mew-card-background: #000;
		--mew-card-border-color: #222;

		--bulma-primary-h: 270;
		.loading-overlay {
			--bulma-loading-background: rgba(50, 50, 50, 0.5);
		}
	}
}

html.mew-prefers-light-mode {
	--mew-default-color: hsl(258, 58%, 42%);
	--mew-default-color--variant: hsl(258, 58%, 55%);
	--mew-text-color: hsl(210, 29%, 24%);
	--mew-text-faded-color: hsl(210, 19%, 44%);
	--mew-background-color: #ececec;
	--mew-shadow-color: rgba(0, 0, 0, 0.1);

	--mew-menu-bg-color: #ddd;
	--mew-menu-fg-color: #222;

	--mew-card-background: #fff;
	--mew-card-border-color: #ddd;

	--bulma-primary-h: 258;
}

html.mew-prefers-dark-mode {
	--mew-default-color: hsl(270, 60%, 51%);
	--mew-default-color--variant: hsl(258, 58%, 38%);
	--mew-text-color: hsl(211, 30%, 86%);
	--mew-text-faded-color: hsl(211, 10%, 66%);
	--mew-background-color: #141414;
	--mew-shadow-color: rgba(0, 0, 0, 0.5);

	--mew-menu-bg-color: #333;
	--mew-menu-fg-color: #ddd;

	--mew-card-background: #000;
	--mew-card-border-color: #222;

	--bulma-primary-h: 270;
	.loading-overlay {
		--bulma-loading-background: rgba(50, 50, 50, 0.5);
	}
}

:root {
	--mew-secondary-color: #aa00ff;
	--mew-default-contrast: #fff;
	--mew-default-radius: 3px;
	--mew-card-radius: 10px;
	--mew-card-shadow-color: var(--mew-shadow-color);
}
html {
	background: var(--mew-background-color);
	accent-color: var(--backdrop-color, var(--mew-default-color));
	caret-color: var(--backdrop-color, var(--mew-default-color));
}

.b-checkbox {
	--bulma-checkbox-checkmark-color: white;
}

.b-tooltip {
	.tooltip-content {
		--bulma-tooltip-color: contrast-color(var(--bulma-tooltip-background-color));
		--bulma-tooltip-background-color: var(--backdrop-color, var(--mew-default-color));
	}
}

.datepicker {
	--bulma-datepicker-today-border: solid 1px var(--mew-default-color);
}

.file.is-primary {
	--bulma-file-name-color-l: 100%;
	--bulma-file-cta-color-l: 100%;
}

.dialog {
	color: var(--mew-text-color);
}

#c-App {
	font-family: "Inter", sans-serif;
	font-optical-sizing: auto;
	font-style: normal;
	-webkit-font-smoothing: antialiased;
	-moz-osx-font-smoothing: grayscale;
	color: var(--mew-text-color);

	--bulma-arrow-color: var(--mew-default-color);

	.label {
		// Override Buefy's color, it's broken in dark theme for some reason
		color: var(--mew-text-color);
	}

	.b-numberinput {
		width: 12em;
	}

	.field-label {
		text-align: left;
		font-weight: bold;
	}
}

a {
	text-decoration: none;
	text-decoration-skip-ink: auto;
	color: var(--mew-secondary-color);
}

a.link {
	--link-color: var(--backdrop-color, var(--mew-default-color));
	color: var(--mew-text-color);
	text-decoration-line: underline;
	text-decoration-color: var(--link-color);

	// Style inspired by https://css-tricks.com/cool-hover-effects-using-background-properties/
	background: linear-gradient(var(--link-color) 0 0) var(--p, 0) / var(--p, 0) no-repeat;
	transition: .3s, background-position 0s;

	&:hover {
		--p: 100%;
		color: contrast-color(var(--link-color));
	}

	.notification & {
		color: inherit;

		&:hover {
			color: contrast-color(var(--link-color));
		}
	}
}

@keyframes logo-reel-rotate {
    from {
        transform: rotate(0deg);
    }
    to {
        transform: rotate(360deg);
    }
}

.loading-overlay svg {
	color: var(--backdrop-color, var(--mew-default-color));
	z-index: 1;

	#reel {
		transform-box: fill-box;
		@media (prefers-reduced-motion: no-preference) {
			animation: logo-reel-rotate 1s linear infinite;
		}
		transform-origin: 10.4px 10.4px;
	}
}

#main {
	grid-area: app-content;
	box-sizing: border-box;
	padding: calc(1em + env(safe-area-inset-top))
		calc(1em + env(safe-area-inset-right))
		calc(1em + env(safe-area-inset-bottom))
		1em;
	overflow: auto;
}

@media screen and (max-width: 450px) {
	body {
		max-width: 100vw;
	}

	#main {
		padding: calc(1em + env(safe-area-inset-top))
			calc(.5em + env(safe-area-inset-right))
			calc(.5em + env(safe-area-inset-bottom))
			calc(1em + env(safe-area-inset-left));
	}
}

button.button.is-primary:not(.is-light) {
	background: linear-gradient(to right, var(--mew-default-color), var(--mew-default-color--variant)) border-box;
	background-size: 150% 100%;
	background-color: transparent;
	color: var(--mew-default-contrast);

	&:hover {
		animation: BackgroundPanning 3s ease infinite;
	}
}

.fullscreen-image .icon {
	svg, svg:hover {
		color: var(--backdrop-color, var(--mew-default-color)) !important;
		// Fix conflict between bulma and v-fullscreen-image
		stroke-width: 2;
	}
	cursor: pointer;
}

/* Inspired from
https://www.stefanjudis.com/today-i-learned/background-clip-is-configurable-for-every-background-gradient-separately/ */
@keyframes BackgroundPanning {
	0% {
		background-position: 0% 50%;
	}

	50% {
		background-position: 100% 50%;
	}

	100% {
		background-position: 0% 50%;
	}
}

/* Transition to slide things in or out of view
 * Inspired from https://codepen.io/kdydesign/pen/VrQZqx
 */
.slideIn-enter-active {
	transition-duration: 0.2s;
	transition-timing-function: ease-in;
}

.slideIn-leave-active {
	transition-duration: 0.2s;
	transition-timing-function: cubic-bezier(0, 1, 0.5, 1);
}

.slideIn-enter-to,
.slideIn-leave-from {
	opacity: 1;
	max-height: 120px;
	overflow: hidden;
}

.slideIn-enter-from,
.slideIn-leave-to {
	opacity: 0;
	overflow: hidden;
	max-height: 0;
}

@keyframes pulsate {
	0% {
		opacity: 1;
	}

	50% {
		opacity: 0;
	}

	100% {
		opacity: 1;
	}
}
</style>
