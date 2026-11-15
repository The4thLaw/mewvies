<template>
	<div id="l-DefaultLayout">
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
			<div class="App__watcher">
				<WatcherAvatar :data="watcherStore.watcher.avatar" :size="isMobile ? 'small' : 'medium'" to="/login" />
			</div>
			<DarkModeSwitch  />
			<span class="App__version">v{{ appVersion }}</span>
		</nav>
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
import { appVersion } from '@/myenv'
import { useUiStore } from '@/stores/ui'
import { useWatcherStore } from '@/stores/watcher'
import { mdiFormatColorText, mdiMovieOpen } from '@mdi/js'
import { useHead } from '@unhead/vue'
import { useMediaQuery } from '@vueuse/core'

const ui = useUiStore()
const watcherStore = useWatcherStore()
watcherStore.revalidate()

const isMobile = useMediaQuery('(max-width: 450px)')

useHead({
	titleTemplate: (title) => !title ? 'Mewvies' : `${title} – Mewvies`
})
</script>

<style lang="scss">
#l-DefaultLayout {
	display: grid;
	grid-template-areas: "app-navigation app-content";
	grid-template-columns: auto 1fr;
	height: 100vh;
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

			a {
				color: inherit;
			}

			svg {
				max-width: 120px;
			}
		}
	}

	> a {
		display: flex;
		align-items: center;
		margin-top: 1.5em;
		margin-right: 2em;
		text-decoration-line: none;

		&:hover {
			text-decoration-line: underline;
			text-decoration-color: var(--backdrop-color, var(--mew-default-color));
		}

		.c-MdiIcon {
			height: 16px;
			color: var(--backdrop-color, var(--mew-default-color));
			transition: color 1s ease;
			margin-right: .5em;
		}

		.nav__linkText {
			color: var(--mew-menu-fg-color);
		}
	}

	.App__spacer {
		flex: 1;
	}

	.App__watcher {
		display: flex;
		justify-content: center;
		margin-bottom: 1em;
	}

	.c-DarkModeSwitch .c-MdiIcon {
		color: inherit;
	}

	.App__version {
		font-size: 60%;
		text-align: center;
	}
}

@media screen and (max-width: 450px) {
	#l-DefaultLayout {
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
				margin: 0;
			}
		}

		.c-DarkModeSwitch {
			display: none;
		}

		.c-App__logo, .nav__linkText, .App__spacer, .App__version {
			color: var(--mew-menu-fg-color);
			display: none;
			font-size: 200%;
		}

		.App__watcher {
			margin-bottom: 0;
		}
	}
}
</style>
