<template>
	<div>
		<b-tabs v-model="activeTab">
			<b-tab-item :label="$t('manage.settings.tab')">
				<b-field :label="$t('manage.settings.tmdbKey')" label-for="tmdbKey">
					<b-input v-model="settingsStore.settings.tmdbKey" id="tmdbKey"/>
				</b-field>
				<b-notification
					type="is-info"
					has-icon
					:closable="false"
				>
					{{ $t('tmdb.info.getKey') }}<br>
					<a href="https://www.themoviedb.org/settings/api" class="link" target="_blank">https://www.themoviedb.org/settings/api</a>
				</b-notification>

				<b-field :label="$t('manage.settings.colorMode')" label-for="colorMode">
					<b-select v-model="watcherStore.watcher.colorMode" id="colorMode">
						<option value="auto">{{ $t(`manage.settings.colorMode.auto.${isBrowserDark?'dark':'light'}`) }}</option>
						<option value="light">{{ $t('manage.settings.colorMode.light') }}</option>
						<option value="dark">{{ $t('manage.settings.colorMode.dark') }}</option>
					</b-select>
				</b-field>
            </b-tab-item>

            <b-tab-item :label="$t('manage.export.tab')">
				<form ref="export-form" method="get" :action="`${apiRoot}manage/export`">
					<b-button
						type="is-primary" icon-left="export"
						@click.prevent="exportDb"
					>
						{{ $t('manage.export.start') }}
					</b-button>
				</form>
            </b-tab-item>

			<b-tab-item :label="$t('manage.import.tab')">
				<b-field class="file is-primary" :class="{ 'has-name': !!importFile }">
					<b-upload v-model="importFile" class="file-label">
						<span class="file-cta">
							<b-icon class="file-icon" icon="file" />
							<span class="file-label">{{ $t('manage.import.file') }}</span>
						</span>
						<span class="file-name" v-if="importFile">
							{{ importFile.name }}
						</span>
					</b-upload>
				</b-field>
				<b-button
					type="is-primary" icon-left="import"
					@click="importDb"
				>
					{{ $t('manage.import.start') }}
				</b-button>
            </b-tab-item>
		</b-tabs>
	</div>
</template>

<script setup lang="ts">
import { apiRoot } from '@/myenv'
import { useMovieStore } from '@/stores/movies'
import { useSettingsStore } from '@/stores/settings'
import { useUiStore } from '@/stores/ui'
import { useWatcherStore } from '@/stores/watcher'
import { usePreferredDark } from '@vueuse/core'
import axios from 'axios'
import { useRouter } from 'vue-router'

const activeTab = ref(0)
const importFile = ref<File | null>(null)
const exportForm = useTemplateRef<HTMLFormElement>('export-form')
const router = useRouter()
const movies = useMovieStore()
const watcherStore = useWatcherStore()
const ui = useUiStore();
const settingsStore = useSettingsStore()
const isBrowserDark = usePreferredDark()

function exportDb() {
	exportForm.value?.submit()
	return false
}

async function importDb() {
	const file = importFile.value
	if (!file) {
		return false
	}

	const data = new FormData()
	data.append('importFile', file)
	let hasError = false

	try {
		ui.loading = true
		const response = await axios.post(`${apiRoot}manage/import`, data, {
			headers: {
				'Content-Type': 'multipart/form-data'
			}
		})
		if (response.status !== 200) {
			console.warn('Failed to import:', {
				status: response.status,
				text: response.statusText
			})
		}
	} catch (e) {
		console.warn('Failed to import:', e)
		hasError = true
	} finally {
		ui.loading = false
		await router.push('/')
		await watcherStore.revalidate()
		void settingsStore.load()
		await movies.loadMovies()
	}
	return hasError
}
</script>
