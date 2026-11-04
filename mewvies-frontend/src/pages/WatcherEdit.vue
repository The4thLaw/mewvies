<template>
	<div class="v-WatcherEdit">
		<form ref="form" @submit.prevent="saveWatcher">
			<b-field :label="$t('field.watcher.name')">
				<b-input v-model="watcher.name" required />
			</b-field>

			<h2>{{ $t('field.watcher.avatar') }}</h2>
			<b-field :label="$t('field.watcher.avatar.style')">
				<b-select v-model="avatarStyleName" required>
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
import { useRouter } from 'vue-router'

const avatarSeed = ref(self.crypto.randomUUID())
function newSeed() {
	avatarSeed.value = self.crypto.randomUUID()
}
const avatarStyleName = ref('bottts-neutral')

const avatarData = computed(() => `${avatarStyleName.value}:${avatarSeed.value}`)

const watcher = ref<Partial<Watcher>>({})
const form = useTemplateRef('form')

const router = useRouter()

async function saveWatcher() {
	if (!form.value?.checkValidity()) {
		return
	}

	watcher.value.avatar = avatarData.value
	const isNew = watcher.value.id === undefined
	watcher.value.id = await watcherService.save(watcher.value)
	if (isNew) {
		localStorage.setItem('mewvies.watcher', JSON.stringify(watcher.value))
		router.push('/')
	} else {
		router.push('/login')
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
