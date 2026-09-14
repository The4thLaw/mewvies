<template>
	<div>
		<b-tabs v-model="activeTab">
            <b-tab-item label="Export">
				<form ref="export-form" method="get" :action="`${apiRoot}/manage/export`">
					<b-button
						type="is-primary" icon-left="export"
						@click="exportDb"
					>
						{{ $t('manage.export.start') }}
					</b-button>
				</form>
            </b-tab-item>
		</b-tabs>
	</div>
</template>

<script setup lang="ts">
import { apiRoot } from '@/myenv'
const activeTab = ref(1)
const exportForm = useTemplateRef<HTMLFormElement>('export-form')

function exportDb() {
	exportForm.value?.submit()
	alert('Hello')
}
</script>
