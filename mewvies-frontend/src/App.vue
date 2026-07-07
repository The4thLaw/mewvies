<template>
	<div id="c-App">
		<nav id="nav">
			<!-- TODO: for the index pages, use child router links to that we preserve the search criteria between the two indexes. Or maybe store the filters in the state? -->
			<!-- TODO: Fix the icons -->
			<router-link :title="$t('nav.top.images')" to="/"><MdiIcon :path="mdiMovieOpen" /></router-link>
			<router-link :title="$t('nav.top.text')" to="/text"><MdiIcon :path="mdiFormatColorText" /></router-link>
			<router-link :title="$t('nav.top.add')" to="/movies/new"><MdiIcon :path="mdiPlus" /></router-link>
			<div class="App__spacer" />
			<span class="App__version">v{{ appVersion }}</span>
		</nav>
		<main id="main">
			<router-view />
		</main>
	</div>
</template>

<script setup lang="ts">
import { appVersion } from '@/myenv'
import { mdiFormatColorText, mdiMovieOpen, mdiPlus } from '@mdi/js'
import { useHead } from '@unhead/vue'

useHead({
	titleTemplate: (title) => !title ? 'Mewvies' : `${title} – Mewvies`
})

</script>

<style lang="scss">
// TODO: have some texture in the default background when there is no image
:root {
	--mew-default-color: hsl(258, 58%, 42%);
	--mew-default-color--light30: hsl(258, 58%, 55%);
	--mew-secondary-color: #aa00ff;
	--mew-default-contrast: #fff;
	--mew-default-radius: 3px;
}

#c-App {
	font-family:
		-apple-system,
		BlinkMacSystemFont,
		"Segoe UI",
		Roboto,
		Arial,
		sans-serif,
		"Apple Color Emoji",
		"Segoe UI Emoji",
		"Segoe UI Symbol";
	-webkit-font-smoothing: antialiased;
	-moz-osx-font-smoothing: grayscale;
	text-align: center;
	color: #2c3e50;
	min-height: 100vh;
}

a {
	text-decoration: none;
	text-decoration-skip-ink: auto;
	color: var(--mew-secondary-color);

	&:hover {
		text-decoration: underline;
	}
}

#nav {
	padding: 0.25em;
	background: var(--backdrop-color, var(--mew-default-color));
	transition: background-color 1s ease;
	display: flex;
	flex-direction: column;
	box-shadow: rgba(0, 0, 0, 0.5) 0 0 1em;
	position: fixed;
	height: 100vh;
	box-sizing: border-box;
	max-width: 4em;

	a {
		display: block;
		margin: 0.5em;
		font-weight: bold;
		text-decoration: none;
		flex: 0;
		height: 32px;

		svg {
			color: var(--backdrop-contrast-color, var(--mew-default-contrast));
			transition: color 1s ease;
		}
	}

	a,
	.App__version {
		color: var(--backdrop-contrast-color, var(--mew-default-contrast));
		transition: color 1s ease;
	}

	.App__spacer {
		flex: 1;
	}

	.App__version {
		font-size: 60%;
	}
}

#main {
	padding: 1em;
	padding-left: 2em;
	margin-left: 5em;
}

@media screen and (max-width: 450px) {
	#nav {
		flex-direction: row;
		justify-content: space-around;
		width: 100vw;
		height: auto;
		bottom: 0;
		z-index: 999;
		max-width: initial;

		.App__spacer {
			display: none;
		}
	}

	#main {
		margin-left: 0;
		padding: 1em 0.5em 5em 0.5em;
	}

	.App__version {
		display: none;
	}
}

/*
 * Generic styles for forms
 */
button,
[type="button"],
[type="reset"],
[type="submit"] {
	background: linear-gradient(to right, var(--mew-default-color), var(--mew-default-color--light30)) border-box;
	color: var(--mew-default-contrast);
	border: 0;
	padding: 0.5em 1em;
	border-radius: var(--mew-default-radius);
	margin: 0.5em 0;
	font-size: 80%;
	font-weight: bold;
	outline: none;
	background-size: 200% 100%;
	cursor: pointer;

	&:hover {
		animation: BackgroundPanning 3s ease infinite;
	}
}

input {
	padding: 0.25em;
	outline: none;

	/* border-width defines the width the blue gradient background (3) */
	border: 1px solid transparent;
	border-radius: 0.25em;

	background:
		/* inside color */
		linear-gradient(to bottom, #fff, #fff) padding-box,
		/* border gradient */
		linear-gradient(to right, var(--mew-default-color), var(--mew-default-color--light30)) border-box;

	&:focus {
		background-size: 400% 100%;
		animation: BackgroundPanning 5s ease infinite;
	}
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
</style>
