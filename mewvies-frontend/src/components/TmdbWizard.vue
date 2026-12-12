<template>
	<b-notification
		v-if="!settings.tmdbKey"
		type="is-warning"
		has-icon
		role="alert"
	>
		{{ $t('tmdb.warning.noKey') }}
	</b-notification>
	<section class="c-TmdbWizard" v-else>
		<b-button v-if="!isWizardActive" class="is-primary" @click="isWizardActive = true">
			{{ $t('tmdb.search.wizard') }}
		</b-button>
		<b-steps
            v-model="activeStep"
			v-if="isWizardActive"
			:has-navigation="false"
        >
            <b-step-item step="1" :label="$t('tmdb.wizard.search')" :clickable="false">
                <b-field :label="$t('tmdb.search.criteria')" label-for="tmdb-searchInput ">
					<b-input v-model="searchInput" @input="searchTMDB" id="tmdb-searchInput"/>
				</b-field>

				<div v-if="tmdbSearchResults?.length" class="c-TmdbWizard__searchResults">
					<div
						v-for="(searchResult) in tmdbSearchResults" :key="searchResult.id"
						class="card"
						@click="selectMovie(searchResult.id)"
						@keyup.enter="selectMovie(searchResult.id)"
					>
						<div class="card-image">
							<figure class="image">
							<img
								:src="`https://image.tmdb.org/t/p/w342/${searchResult.poster_path}`"
								:alt="$t('tmdb.search.poster.for', {title: movie.localTitle})"
							/>
							</figure>
						</div>
						<div class="card-content">
							<p class="title is-5" v-if="props.type === 'MOVIE'">
								{{ (searchResult as MovieResultItem).title }}
							</p>
							<p class="title is-5" v-else>
								{{ (searchResult as TVSeriesResultItem).name }}
							</p>
							<p
								v-if="props.type === 'MOVIE'
									&& (searchResult as MovieResultItem).title !== (searchResult as MovieResultItem).original_title"
								class="subtitle is-6">
								{{ (searchResult as MovieResultItem).original_title }}
							</p>
							<p
								v-if="props.type === 'MOVIE'
									&& (searchResult as MovieResultItem).release_date"
									class="subtitle is-6">
								({{ (searchResult as MovieResultItem).release_date.substring(0, 4) }})
							</p>
							<b-rate
								v-if="searchResult.vote_average"
								v-model="searchResult.vote_average"
								:max="5"
								:disabled="true"
							/>
							<p v-if="searchResult.overview">
								{{ searchResult.overview }}
							</p>
						</div>
					</div>
				</div>
            </b-step-item>

			<b-step-item step="2" :label="$t('tmdb.wizard.cover')" :clickable="activeStep > 0">
				<div class="c-TmdbWizard__artList c-TmdbWizard__artList--covers">
					<div v-for="(poster, i) in availablePosters" :key="poster.file_path">
						<input
							type="radio" v-model="selectedPoster"
							:id="`poster_${i}`"
							:value="poster.file_path"
						/>
						<label
							:for="`poster_${i}`"
							@click="activeStep++"
							@keyup.enter="activeStep++"
						>
							<img
								:src="`https://image.tmdb.org/t/p/w300/${poster.file_path}`"
								:alt="$t('tmdb.search.poster.for', {title: movie.localTitle})"
							>
						</label>
					</div>
				</div>

				<b-button class="is-primary" @click="activeStep++">
					{{ $t('tmdb.wizard.next') }}
				</b-button>
            </b-step-item>

			<b-step-item step="3" :label="$t('tmdb.wizard.backdrop')" :clickable="activeStep > 0">
				<div class="c-TmdbWizard__artList c-TmdbWizard__artList--backdrops">
					<div v-for="(backdrop, i) in availableBackdrops" :key="backdrop.file_path">
						<input
							type="radio" v-model="selectedBackdrop"
							:id="`backdrop_${i}`"
							:value="backdrop.file_path"
						/>
						<label
							:for="`backdrop_${i}`"
						>
							<img
								:src="`https://image.tmdb.org/t/p/w342/${backdrop.file_path}`"
								:alt="$t('tmdb.search.backdrop.for', {title: movie.localTitle})"
							>
						</label>
					</div>
				</div>

				<b-button class="is-primary" @click="confirmSelection">
                    {{ $t('tmdb.wizard.confirm') }}
                </b-button>
            </b-step-item>
		</b-steps>
		<b-button v-if="isWizardActive" class="is-danger" @click="isWizardActive = false">
			{{ $t('tmdb.search.cancel') }}
		</b-button>
	</section>
</template>

<script setup lang="ts">
import { imageLanguages, useTmdb } from '@/services/tmdb'
import { useSettingsStore } from '@/stores/settings'
import type { ImageItem, MovieDetails, MovieImages, MovieResultItem, TVImages, TVSeriesDetails, TVSeriesResultItem } from '@lorenzopant/tmdb'
import debounce from 'lodash.debounce'
import { storeToRefs } from 'pinia'

const activeStep = ref(0)
const isWizardActive = defineModel<boolean>({ required: true })
const props = defineProps<{
	type: 'MOVIE' | 'TV'
}>()
const searchInput = ref('')

const emit = defineEmits<{
  (event: 'select', data: Partial<Movie>): void;
}>();

const movie = ref<Partial<Movie>>({})
watch(isWizardActive, () => {
	movie.value = {}
	activeStep.value = 0
	// Reset the search
	searchInput.value = ''
	tmdbSearchResults.value = []
})


const tmdbSearchResults = ref<MovieResultItem[] | TVSeriesResultItem[] | undefined>(undefined)
const availablePosters = ref<ImageItem[]>([])
const availableBackdrops = ref<ImageItem[]>([])
const selectedPoster = ref('')
const selectedBackdrop = ref('')
const tmdb = useTmdb()
const { settings } = storeToRefs(useSettingsStore())

const searchTMDB = debounce(async () => {
	if (!searchInput.value || searchInput.value.length <= 3) {
		console.debug('Value too short to search for')
		tmdbSearchResults.value = undefined
		return
	}

	// See supported sizes on https://developer.themoviedb.org/reference/configuration-details
	if (props.type === 'MOVIE') {
		tmdbSearchResults.value = (await tmdb.api.value.search.movies({query: searchInput.value})).results
	} else {
		tmdbSearchResults.value = (await tmdb.api.value.search.tv_series({query: searchInput.value})).results
	}
	// Normalize votes on 5 rather than 10
	for (const res of tmdbSearchResults.value) {
		res.vote_average = Math.round(res.vote_average / 2)
	}
}, 500)

watch(() => props.type, () => {
	tmdbSearchResults.value = []
	void searchTMDB()
})

async function selectMovie(tmdbId: number) {
	let tmdbData: MovieDetails | TVSeriesDetails
	// Re-fetch detailed data
	if (props.type === 'MOVIE') {
		tmdbData = await tmdb.api.value.movies.details({ movie_id: tmdbId })
		movie.value.localTitle = tmdbData.title
		movie.value.originalTitle = tmdbData.original_title
		movie.value.duration = tmdbData.runtime
		movie.value.year = Number.parseInt(tmdbData.release_date.substring(0, 4))
	} else {
		tmdbData = await tmdb.api.value.tv_series.details({ series_id: tmdbId })
		movie.value.localTitle = tmdbData.name
		movie.value.originalTitle = tmdbData.original_name
		movie.value.year = Number.parseInt(tmdbData.first_air_date.substring(0, 4))
	}

	movie.value.tmdbID = tmdbData.id

	activeStep.value++

	let allImages: MovieImages | TVImages | undefined = undefined
	if (props.type === 'MOVIE') {
		allImages = await tmdb.api.value.movies.images({
			movie_id: tmdbData.id,
			include_image_language: imageLanguages
		})
	} else {
		allImages = await tmdb.api.value.tv_series.images({
			series_id: tmdbData.id,
			include_image_language: imageLanguages
		})
	}
	if (allImages) {
		availablePosters.value = allImages.posters
			.slice(0, import.meta.env.VITE_TMDB_MAX_IMAGES)
		availableBackdrops.value = allImages.backdrops
			.slice(0, import.meta.env.VITE_TMDB_MAX_IMAGES)
	} else {
		availablePosters.value = []
		availableBackdrops.value = []
	}

	movie.value.coverUrl = undefined
	movie.value.backdropUrl = undefined
}

function confirmSelection() {
	if (selectedPoster.value) {
		movie.value.coverUrl = 'https://image.tmdb.org/t/p/original' + selectedPoster.value
	} else {
		movie.value.coverUrl = undefined
	}
	if (selectedBackdrop.value) {
		movie.value.backdropUrl = 'https://image.tmdb.org/t/p/original' + selectedBackdrop.value
	} else {
		movie.value.backdropUrl = undefined
	}
	emit('select', movie.value)
	isWizardActive.value = false
}

</script>

<style lang="scss">
.c-TmdbWizard {
	.is-danger {
		margin-left: 1rem;
	}

	.subtitle:has(+ .subtitle) {
		margin-bottom: 0;
	}

	.card {
		display: flex;
		flex-direction: row;
		overflow: hidden;
		width: 100%;
		cursor: pointer;

		@media(width <= 600px) {
			flex-direction: column;
		}

		.card-image {
			min-width: 200px;
			flex: 0;

			img {
				border-radius: 0;
			}
		}
	}

	&__artList {
		display: grid;
		grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  		gap: 1em;

		&--backdrops {
			grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
		}

		input {
			display: none;

			&:checked + label {
				border-color: var(--mew-default-color);
				background-color: var(--mew-default-color--variant);
			}
		}

		label {
			display: block;
			text-align: center;
			cursor: pointer;
			padding: 0.5em;
			border: 1px solid transparent;
			border-radius: var(--bulma-control-radius);
		}
	}

	.b-steps .steps .step-items .step-item.is-previous .step-marker {
		color: contrast-color(var(--bulma-step-previous-background-color));
	}
}
</style>
