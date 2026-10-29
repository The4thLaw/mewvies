<template>
	<div id="c-App">
		<nav id="nav">
			<div class="c-App__logo">
				<div class="c-App__logoIcon">
					<MewviesLogo  />
				</div>
				<div class="c-App__logoText">mewvies</div>
			</div>
			<router-link to="/">
				<MdiIcon :path="mdiMovieOpen" />
				<span class="nav__linkText">{{ $t('nav.top.images') }}</span>
			</router-link>
			<router-link :title="$t('nav.top.text')" to="/text">
				<MdiIcon :path="mdiFormatColorText" />
				<span class="nav__linkText">{{ $t('nav.top.text') }}</span>
			</router-link>
			<router-link :title="$t('nav.top.add')" to="/movies/new">
				<MdiIcon icon="plus" />
				<span class="nav__linkText">{{ $t('nav.top.add') }}</span>
			</router-link>
			<router-link :title="$t('nav.manage')" to="/manage">
				<MdiIcon icon="cogs" />
				<span class="nav__linkText">{{ $t('nav.manage') }}</span>
			</router-link>
			<div class="App__spacer" />
			<!-- TODO: extract to a specific component -->
			<div class="App__uiMode">
				<MdiIcon :path="mdiBrightness5" />
				<b-switch v-model="isSelectedDark" size="is-small"></b-switch>
				<MdiIcon :path="mdiBrightness2" />
			</div>
			<span class="App__version">v{{ appVersion }}</span>
		</nav>
		<main id="main">
			<router-view />
			<b-loading v-model="ui.loading">
				<MewviesLogo />
			</b-loading>
		</main>
	</div>
</template>

<script setup lang="ts">
import MewviesLogo from '@/assets/img/logo.svg'
import { appVersion } from '@/myenv'
import { mdiBrightness2, mdiBrightness5, mdiFormatColorText, mdiMovieOpen } from '@mdi/js'
import { useHead } from '@unhead/vue'
import { usePreferredDark } from '@vueuse/core'
import { useSettingsStore } from './stores/settings'
import { useUiStore } from './stores/ui'

const ui = useUiStore()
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

useHead({
	titleTemplate: (title) => !title ? 'Mewvies' : `${title} – Mewvies`
})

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
		.file.is-primary {
			--bulma-file-name-color-l: 100%;
			--bulma-file-cta-color-l: 100%;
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
	.file.is-primary {
		--bulma-file-name-color-l: 100%;
		--bulma-file-cta-color-l: 100%;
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
	height: 100vh;
	display: grid;
	grid-template-areas: "app-navigation app-content";
	grid-template-columns: auto 1fr;

	--bulma-arrow-color: var(--mew-default-color);

	.label {
		// Override Buefy's color, it's broken in dark theme for some reason
		color: var(--mew-text-color);
	}

	.b-numberinput {
		width: 12em;
	}
}

a {
	text-decoration: none;
	text-decoration-skip-ink: auto;
	color: var(--mew-secondary-color);

	&:not(.step-link):hover {
		text-decoration: underline;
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
		animation: logo-reel-rotate 1s linear infinite;
		transform-origin: 10.4px 10.4px;
	}
}


#nav {
	grid-area: app-navigation;
	height: 100vh;

	box-sizing: border-box;
	padding: calc(1em + env(safe-area-inset-top))
		.75em
		calc(.25em + env(safe-area-inset-bottom))
		calc(.75em + env(safe-area-inset-left));

	display: flex;
	flex-direction: column;

	font-size: 90%;
	background: var(--mew-menu-bg-color);
	box-shadow: 0px 0px 10px 7px var(--mew-shadow-color);

	.c-App__logo {
		margin-bottom: 2em;
		text-align: center;

		.c-App__logoText {
			font-variant: small-caps;
			font-weight: bold;
			letter-spacing: .3em;
		}

		.c-App__logoIcon {
			color: var(--backdrop-color, var(--mew-default-color));
			transition: color 1s ease;

			svg {
				max-width: 120px;
			}
		}
	}


	.c-MdiIcon {
		color: var(--backdrop-color, var(--mew-default-color));
		transition: color 1s ease;
		margin-right: .5em;
	}

	a {
		display: flex;
		align-items: center;
		margin-top: 1.5em;
		margin-right: 2em;
		text-decoration-color: var(--backdrop-color, var(--mew-default-color));

		.c-MdiIcon {
			height: 16px;
		}

		.nav__linkText {
			color: var(--mew-menu-fg-color);
		}
	}

	.App__spacer {
		flex: 1;
	}

	.App__uiMode {
		margin-bottom: 1em;
		display: flex;
		justify-content: center;

		.switch input[type="checkbox"]:checked + .check {
			background: var(--bulma-switch-background-color);
		}

		.c-MdiIcon {
			height: 24px;
			color: inherit;
		}
	}

	.App__version {
		font-size: 60%;
		text-align: center;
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
	#c-App {
		grid-template-rows: 1fr auto;
		grid-template-columns: auto;
		grid-template-areas:
			"app-content"
			"app-navigation";
	}
	#nav {
		height: auto;
		flex-direction: row;
		justify-content: space-around;
		padding: .5em
			calc(.25em + env(safe-area-inset-right))
			calc(.25em + env(safe-area-inset-bottom))
			calc(.25em + env(safe-area-inset-left));
		background: var(--backdrop-color, var(--mew-default-color));
		transition: background-color 1s ease;

		a {
			margin: 0;

			.c-MdiIcon {
				height: 32px;
				// First is a fallback
				color: var(--backdrop-contrast-color, var(--mew-default-contrast));
				color: contrast-color(var(--backdrop-color, var(--mew-default-color)));
				transition: color 1s ease;
			}
		}

		.App__uiMode {
			display: none;
		}
	}

	#main {
		padding: calc(1em + env(safe-area-inset-top))
			calc(.5em + env(safe-area-inset-right))
			calc(.5em + env(safe-area-inset-bottom))
			calc(1em + env(safe-area-inset-left));
	}

	.c-App__logo, .nav__linkText, .App__spacer, .App__version {
		color: var(--mew-menu-fg-color);
		display: none;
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
