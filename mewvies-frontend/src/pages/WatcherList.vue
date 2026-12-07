<template>
	<section class="v-WatcherList">
		<h1>{{ $t('watcher.list.who') }}</h1>
		<div class="v-WatcherList__avatars" :class="{ 'v-WatcherList__avatars--modify': isEdit || isDelete }">
			<div v-for="watcher of watchers" :key="watcher.id" class="v-WatcherList__avatar">
				<WatcherAvatar
					v-if="watcher.avatar"
					:data="watcher.avatar" :to="isEdit ? `/watchers/${watcher.id}/edit` : undefined"
					clickable @click="handleClick(watcher)"
				/>
				<div v-if="watcher.name" class="v-WatcherList__name">{{watcher.name}}</div>
			</div>

			<div class="v-WatcherList__avatar v-WatcherList__avatar--add">
				<WatcherAvatar data="+" to="/watchers/new" />
			</div>
		</div>

		<div class="v-WatcherList__actions">
			<b-button v-if="!isEdit && !isDelete" @click="isEdit = true">
				{{ $t('button.watcher.edit') }}
			</b-button>
			<b-button v-if="!isEdit && !isDelete" @click="isDelete = true">
				{{ $t('button.watcher.delete') }}
			</b-button>
			<b-button v-if="isEdit || isDelete" @click="isEdit = false; isDelete = false">
				{{ $t('button.watcher.cancel') }}
			</b-button>
		</div>
	</section>
</template>

<script setup lang="ts">
import watcherService from '@/services/watcher-service'
import { useUiStore } from '@/stores/ui'
import { useWatcherStore } from '@/stores/watcher'
import { useHead } from '@unhead/vue'
import { useI18n } from 'vue-i18n'
import { useRouter } from 'vue-router'

const isEdit = ref(false)
const isDelete = ref(false)
const watchers = ref<Watcher[]>([])

const ui = useUiStore()
const router = useRouter()
const { t } = useI18n()
const watcherStore = useWatcherStore()

useHead({
	title: t('watcher.list.who')
})

async function handleClick(watcher: Watcher) {
	if (isEdit.value) {
		// Handled by a regular link
	} else if (isDelete.value) {
		if (confirm(t('button.watcher.delete.confirm'))) {
			ui.loading = true
			await watcherService.delete(watcher)
			isDelete.value = false
			void setup()
		}
	} else {
		await watcherStore.selectWatcher(watcher)
		void router.push('/')
	}
}

async function setup() {
	ui.loading = true
	watchers.value = await watcherService.findAll()
	ui.loading = false
}

void setup()
</script>

<style lang="scss">
.v-WatcherList {
	h1 {
		text-align: center;
	}

	&__avatars {
		display: flex;
		gap: 2em;
		flex-direction: row;
		flex-wrap: wrap;
		justify-content: center;
		margin-top: 4em;

		@media (prefers-reduced-motion: no-preference) {
			&--modify :not(.v-WatcherList__avatar--add) {
				.c-WatcherAvatar {
					animation: shake .3s linear infinite;
				}
			}
		}
	}
	&__avatar {
		display: flex;
		flex-direction: column;
		align-items: center;
	}

	&__name {
		font-size: 150%;
		margin-top: 0.5em;
	}

	&__actions {
		margin-top: 3em;
		display: flex;
		gap: 2em;
		justify-content: center;
	}
}

@keyframes shake {
	from {
		transform: rotate(0deg);
	}

	25% {
		transform: rotate(10deg);
	}

	75% {
		transform: rotate(-10deg);
	}

	to {
		transform: rotate(0deg);
	}
}
</style>
