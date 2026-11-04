<template>
	<section id="v-WatcherList">
		<div class="v-WatcherList__avatars">
			<div v-for="watcher of watchers" :key="watcher.id" class="v-WatcherList__avatar">
				<WatcherAvatar :data="watcher.avatar" :to="`watchers/${watcher.id}/edit`"/>
				<div class="v-WatcherList__name">{{watcher.name}}</div>
			</div>

			<div class="v-WatcherList__avatar">
				<WatcherAvatar data="+" to="/watchers/new" />
			</div>
		</div>
	</section>
</template>

<script setup lang="ts">
// TODO: loading pane
// TODO: layout
// TODO: edit/delete buttons
import watcherService from '@/services/watcher-service'

const watchers = ref<Watcher[]>([])

async function setup() {
	watchers.value = await watcherService.findAll()
}

setup()
</script>

<style lang="scss">
.v-WatcherList {
	&__avatars {
		display: flex;
		gap: 2em;
		flex-direction: row;
		justify-content: center;
		margin-top: 4em;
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
}
</style>
