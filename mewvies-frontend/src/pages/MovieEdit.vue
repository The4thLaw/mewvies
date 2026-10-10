<template>
	<div class="v-MovieEdit">
		<form @submit.prevent="saveMovie">
			<b-field :label="$t('field.movie.type')">
				<b-radio v-model="movie.type" name="movieType" native-value="MOVIE">
					{{ $t('field.movie.type.movie') }}
				</b-radio>
				<b-radio v-model="movie.type" name="movieType" native-value="TV">
					{{ $t('field.movie.type.tv') }}
				</b-radio>
			</b-field>

			<TmdbWizard
				class="mb-4"
				v-if="movie.type"
				v-model="isWizardActive" :type="movie.type"
				@select="selectMovie"
			/>

			<template v-if="!isWizardActive">
				<b-field :label="$t('field.movie.localTitle')">
					<b-input v-model="movie.localTitle" required />
				</b-field>

				<b-field :label="$t('field.movie.originalTitle')">
					<b-input v-model="movie.originalTitle" required />
				</b-field>

				<b-field :label="$t('field.movie.sortTitle')">
					<b-input v-model="movie.sortTitle" />
				</b-field>

				<b-field :label="$t('field.movie.groupingName')">
					<b-autocomplete
						v-model="movie.groupingName"
						ref="autocomplete"
						:data="movieStore.groupings"
						:open-on-focus="true"
					/>
				</b-field>

				<b-field :label="$t('field.movie.groupingNumber')" v-if="movie.groupingName">
					<b-numberinput v-model="movie.groupingNumber" :required="!!movie.groupingName" />
				</b-field>

				<b-field v-if="movie.type === 'MOVIE'" :label="$t('field.movie.duration.edit')">
					<b-numberinput v-model="movie.duration" />
				</b-field>

				<b-field :label="$t('field.movie.year')">
					<b-numberinput v-model="movie.year" />
				</b-field>

				<b-field :label="$t('field.movie.medium')">
					<b-select v-model="movie.medium" required>
							<option value="Blu-Ray">Blu-Ray</option>
							<option value="DVD">DVD</option>
							<option value="DVD Rip">DVD Rip</option>
							<option value="AVI">AVI</option>
					</b-select>
				</b-field>

				<b-field :label="$t('field.movie.versions')">
					<b-checkbox v-model="movie.originalVersion">{{ $t('field.movie.versions.value.original') }}</b-checkbox>
					<b-checkbox v-model="movie.translated">{{ $t('field.movie.versions.value.translated') }}</b-checkbox>
					<b-checkbox v-model="movie.subtitled">{{ $t('field.movie.versions.value.subtitled') }}</b-checkbox>
				</b-field>

				<b-field>
					<b-checkbox v-model="movie.viewed">{{ $t('field.movie.viewed') }}</b-checkbox>
				</b-field>

				<b-field :label="$t('field.movie.comment')">
					<b-input v-model="movie.comment" />
				</b-field>

				<b-field :label="$t('field.movie.loanedTo')">
					<b-input v-model="movie.loanedTo" />
				</b-field>

				<b-field :label="$t('field.movie.loanDate')">
					<b-datepicker
						v-model="movie.loanDate"
						:show-week-number="false"
						locale="fr"
						icon="calendar-today"
						:icon-right="movie.loanDate ? 'close-circle' : ''"
						icon-right-clickable
						@icon-right-click="movie.loanDate = undefined"
						trap-focus
					/>
				</b-field>

				<div class="v-MovieEdit__actions">
					<b-button type="is-primary" @click="saveMovie">
						{{ $t('button.movie.save') }}
					</b-button>
				</div>
			</template>
		</form>
	</div>
</template>

<script setup lang="ts">
import TmdbWizard from '@/components/TmdbWizard.vue'
import movieService from '@/services/movie-service'
import { useMovieStore } from '@/stores/movies'
import { useUiStore } from '@/stores/ui'
import { useHead } from '@unhead/vue'
import { useI18n } from 'vue-i18n'
import { useRoute, useRouter } from 'vue-router'

const { t } = useI18n()
const route = useRoute()
const router = useRouter()
const movieStore = useMovieStore()
const ui = useUiStore()

const DEFAULT_MOVIE: Partial<Movie> = {
	type: 'MOVIE',
	medium: 'Blu-Ray',
	originalVersion: true,
	translated: true,
	subtitled: true,
	version: 0
}
const getDefaultMovie = () => JSON.parse(JSON.stringify(DEFAULT_MOVIE)) as Partial<Movie>

const movie = ref<Partial<Movie>>(getDefaultMovie())
const isWizardActive = ref(false)

useHead({
	title: () => movie.value.id ? movie.value.localTitle : t('nav.top.add')
})

async function loadData() {
	ui.loading = true
	movie.value = getDefaultMovie()

	const id = parseInt(route.params.id as string, 10)
	if (id) {
		const loaded = await movieService.findById(id)
		if (!loaded) {
			console.warn('Could not find movie with id', id)
			return
		}
		movie.value = loaded
	}
	ui.loading = false
}

loadData()
watch(route, loadData)

function selectMovie(selected: Partial<Movie>) {
	movie.value.localTitle = selected.localTitle
	movie.value.originalTitle = selected.originalTitle
	movie.value.duration = selected.duration
	movie.value.year = selected.year
	movie.value.tmdbID = selected.tmdbID
	movie.value.coverUrl = selected.coverUrl
	movie.value.backdropUrl = selected.backdropUrl
}

async function saveMovie() {
	ui.loading  = true
	const id = await movieService.save(movie.value)
	await movieStore.loadMovies()
	router.push(`/movies/${id}/view`)
	ui.loading  = false
}

function inferSortTitle(title: string | undefined): string {
	const particle = /^(le |la |les |l'|un |une |des |d'|the |a )/i
	if (title?.match(particle)) {
		return title.replace(particle, '')
	}
	return ''
}

watch(() => movie.value.localTitle, (newVal, oldVal) => {
	// Normalize sort values
	oldVal = oldVal ?? ''
	const currentSort = movie.value.sortTitle ?? ''

	const oldSort = inferSortTitle(oldVal)
	if (oldSort === currentSort) {
		// The value was not overridden manually, we can replace it
		movie.value.sortTitle = inferSortTitle(newVal)
	}
})
</script>

<style lang="scss">
.v-MovieEdit {
	text-align: left;
	max-width: 60em;
	margin: auto;

	&__searchResults {
		display: flex;
		flex-flow: row wrap;
		margin-top: 0.5em !important;
		padding: 0.5em !important;
		border: 1px dashed var(--mew-default-color);

		li {
			width: 12em;
			margin-bottom: 1em;
			margin-right: 1em;
			cursor: pointer;
		}

		img {
			margin-top: .2em;
		}
	}

	&__resultTitle {
		display: block;
		font-weight: bold;
		font-size: 90%;
		margin-bottom: .2em;
	}

	&__resultOrigTitle,
	&__resultYear {
		display: block;
		font-size: 80%;
	}

	&__links {
		display: flex;

		>* {
			flex: 1;
		}

		.v-MoviesDetails__nextLink {
			text-align: right;
		}
	}

	&__actions {
		display: flex;
		justify-content: space-around;
		margin-top: 2em;
	}
}

#v-MovieEdit__typeField label {
	margin-right: 1em;
}
</style>
