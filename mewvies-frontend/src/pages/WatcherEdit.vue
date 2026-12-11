<template>
	<div class="v-WatcherEdit">
		<form ref="form" @submit.prevent="saveWatcher">
			<b-field :label="$t('field.watcher.name')" label-for="watcher-name">
				<b-input v-model="watcher.name" required id="watcher-name" />
			</b-field>

			<h2>{{ $t('field.watcher.avatar') }}</h2>
			<b-field :label="$t('field.watcher.avatar.style')" label-for="avatar-style-name">
				<b-select v-model="avatarStyleName" required id="avatar-style-name">
					<option value="bottts-neutral">Bottts Neutral</option>
					<option value="clay">Clay</option>
					<option value="critters">Critters</option>
					<option value="sprouts">Sprouts</option>
				</b-select>
			</b-field>

			<b-field :label="$t('field.watcher.avatar.value')">
				<b-button @click="newSeed" icon-left="autorenew">
					{{ $t('field.watcher.avatar.value.new') }}
				</b-button>
			</b-field>
			<WatcherAvatar :data="avatarData" />

			<div class="v-WatcherEdit__actions">
				<b-button type="is-primary" @click="saveWatcher">
					{{ $t('button.watcher.save') }}
				</b-button>
			</div>
		</form>
	</div>
</template>

<script setup lang="ts">
import watcherService from '@/services/watcher-service'
import { useUiStore } from '@/stores/ui'
import { useWatcherStore } from '@/stores/watcher'
import { v4 as uuidv4 } from 'uuid'
import { useRoute, useRouter } from 'vue-router'

const avatarSeed = ref<string>(uuidv4())
function newSeed() {
	avatarSeed.value = uuidv4()
}
const avatarStyleName = ref('bottts-neutral')

const avatarData = computed(() => `${avatarStyleName.value}:${avatarSeed.value}`)

const watcher = ref<Partial<Watcher>>({})
const form = useTemplateRef('form')

const ui = useUiStore()
const route = useRoute()
const router = useRouter()
const watcherStore = useWatcherStore()

async function loadData() {
	ui.loading = true
	watcher.value = {}

	const id = Number.parseInt(route.params.id as string, 10)
	if (id) {
		const loaded = await watcherService.findById(id)
		if (!loaded) {
			console.warn('Could not find watcher with id', id)
			return
		}
		watcher.value = loaded
		avatarStyleName.value = watcher.value.avatar?.split(':')[0] ?? 'bottts-neutral'
		avatarSeed.value = watcher.value.avatar?.split(':')[1] ?? uuidv4()
	}
	ui.loading = false
}

void loadData()
watch(route, loadData)

async function saveWatcher() {
	if (!form.value?.checkValidity()) {
		return
	}

	watcher.value.avatar = avatarData.value
	const isNew = watcher.value.id === undefined
	watcher.value.id = await watcherService.save(watcher.value)
	if (isNew) {
		await watcherStore.selectWatcher(watcher.value as Watcher)
		void router.push('/')
	} else {
		void router.push('/login')
	}
}
</script>

<style lang="scss">
.v-WatcherEdit {
	text-align: left;
	max-width: 60em;
	margin: auto;

	h2 {
		font-weight: bold;
		font-size: 150%;
	}

	&__actions {
		display: flex;
		justify-content: space-around;
		margin-top: 2em;
	}
}
</style>
