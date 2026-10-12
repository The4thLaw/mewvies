<template>
	<section class="c-TmdbWizard">
		<b-button v-if="!isWizardActive" class="is-primary" @click="isWizardActive = true">
			{{ $t('tmdb.search.wizard') }}
		</b-button>
		<b-steps
            v-model="activeStep"
			v-if="isWizardActive"
			:has-navigation="false"
        >
            <b-step-item step="1" label="Recherche" :clickable="false">
                <b-field :label="$t('tmdb.search.criteria')">
					<b-input v-model="searchInput" @input="searchTMDB" />
				</b-field>

				<ul v-if="tmdbSearchResults?.length" class="c-TmdbWizard__searchResults">
					<!-- TODO: change styling, gather more information, paginate -->
					<template v-if="props.type === 'MOVIE'">
						<li v-for="searchResult in movieResults" :key="searchResult.id"
								@click="selectMovie(searchResult.id)">
							<span class="c-TmdbWizard__resultTitle">
								{{ searchResult.title }}
							</span>
							<span v-if="searchResult.title !== searchResult.original_title"
								class="c-TmdbWizard__resultOrigTitle">
								{{ searchResult.original_title }}
							</span>
							<span v-if="searchResult.release_date" class="c-TmdbWizard__resultYear">
								({{ searchResult.release_date.substring(0, 4) }})
							</span>
							<img v-if="searchResult.poster_path"
								:src="`https://image.tmdb.org/t/p/w154/${searchResult.poster_path}`">
						</li>
					</template>
					<template v-else>
						<li v-for="searchResult in tvResults" :key="searchResult.id"
								@click="selectMovie(searchResult.id)">
							<template v-if="props.type === 'TV'">
								<span class="c-TmdbWizard__resultTitle">
									{{ searchResult.name }}
								</span>
								<span v-if="searchResult.first_air_date" class="c-TmdbWizard__resultYear">
									({{ searchResult.first_air_date.substring(0, 4) }})
								</span>
								<img v-if="searchResult.poster_path"
									:src="`https://image.tmdb.org/t/p/w154/${searchResult.poster_path}`">
							</template>
						</li>
					</template>
				</ul>
            </b-step-item>

			<b-step-item step="2" label="Jaquette" :clickable="activeStep > 0">
				<img v-for="poster in availablePosters"
						:key="poster.file_path"
						:src="`https://image.tmdb.org/t/p/w154/${poster.file_path}`"
						@click="selectPoster(poster)">

				<b-button class="is-primary" @click="activeStep++">
					{{ $t('tmdb.search.next') }}
				</b-button>
            </b-step-item>

			<b-step-item step="3" label="Image de fond" :clickable="activeStep > 0">
				<img v-for="backdrop in availableBackdrops"
					:key="backdrop.file_path"
					:src="`https://image.tmdb.org/t/p/w154/${backdrop.file_path}`"
					@click="selectBackdrop(backdrop)">
				<b-button class="is-primary" @click="confirmSelection">
					{{ $t('tmdb.search.confirm') }}
				</b-button>
            </b-step-item>
		</b-steps>
		<b-button v-if="isWizardActive" class="is-danger" @click="isWizardActive = false">
			{{ $t('tmdb.search.cancel') }}
		</b-button>
	</section>
</template>

<script setup lang="ts">
import tmdb, { imageLanguages } from '@/services/tmdb'
import type { ImageItem, MovieDetails, MovieImages, MovieResultItem, TVImages, TVSeriesDetails, TVSeriesResultItem } from '@lorenzopant/tmdb'
import debounce from 'lodash.debounce'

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

type SelectableImageItem =  ImageItem & {
	selected: boolean
}

const tmdbSearchResults = ref<MovieResultItem[] | TVSeriesResultItem[] | undefined>(undefined)
const movieResults = computed(() => tmdbSearchResults.value as MovieResultItem[])
const tvResults = computed(() => tmdbSearchResults.value as TVSeriesResultItem[])
const availablePosters = ref<SelectableImageItem[]>([])
const availableBackdrops = ref<SelectableImageItem[]>([])

const searchTMDB = debounce(async () => {
	if (!searchInput.value || searchInput.value.length <= 3) {
		console.debug('Value too short to search for')
		tmdbSearchResults.value = undefined
		return
	}

	// See supported sizes on https://developer.themoviedb.org/reference/configuration-details
	if (props.type === 'MOVIE') {
		tmdbSearchResults.value = (await tmdb.search.movies({query: searchInput.value})).results
	} else {
		tmdbSearchResults.value = (await tmdb.search.tv_series({query: searchInput.value})).results
	}
}, 500)
watch(() => props.type, () => {
	tmdbSearchResults.value = []
	searchTMDB()
})

async function selectMovie(tmdbId: number) {
	let tmdbData: MovieDetails | TVSeriesDetails
	// Re-fetch detailed data
	if (props.type === 'MOVIE') {
		tmdbData = await tmdb.movies.details({ movie_id: tmdbId })
		movie.value.localTitle = tmdbData.title
		movie.value.originalTitle = tmdbData.original_title
		movie.value.duration = tmdbData.runtime
		movie.value.year = parseInt(tmdbData.release_date.substring(0, 4))
	} else {
		tmdbData = await tmdb.tv_series.details({ series_id: tmdbId })
		movie.value.localTitle = tmdbData.name
		movie.value.originalTitle = tmdbData.original_name
		movie.value.year = parseInt(tmdbData.first_air_date.substring(0, 4))
	}

	movie.value.tmdbID = tmdbData.id

	activeStep.value++

	let allImages: MovieImages | TVImages | undefined = undefined
	if (props.type === 'MOVIE') {
		allImages = await tmdb.movies.images({
			movie_id: tmdbData.id,
			include_image_language: imageLanguages
		})
	} else {
		allImages = await tmdb.tv_series.images({
			series_id: tmdbData.id,
			include_image_language: imageLanguages
		})
	}
	if (allImages) {
		availablePosters.value = allImages.posters
			.slice(0, import.meta.env.VITE_TMDB_MAX_IMAGES)
			.map(i => ({...i, selected: false}))
		availableBackdrops.value = allImages.backdrops
			.slice(0, import.meta.env.VITE_TMDB_MAX_IMAGES)
			.map(i => ({...i, selected: false}))
	} else {
		availablePosters.value = []
		availableBackdrops.value = []
	}

	movie.value.coverUrl = undefined
	movie.value.backdropUrl = undefined
}

function selectPoster(poster: SelectableImageItem) {
	availablePosters.value.forEach(i => i.selected = false)
	poster.selected = true
	movie.value.coverUrl = 'https://image.tmdb.org/t/p/original' + poster.file_path
	activeStep.value++
	console.debug(`Set the cover to ${movie.value.coverUrl}`)
}


function selectBackdrop(backdrop: SelectableImageItem) {
	availablePosters.value.forEach(i => i.selected = false)
	backdrop.selected = true
	movie.value.backdropUrl = 'https://image.tmdb.org/t/p/original' + backdrop.file_path
	console.debug(`Set the backdrop to ${movie.value.backdropUrl}`)
}

function confirmSelection() {
	emit('select', movie.value)
	isWizardActive.value = false
}

</script>

<style lang="scss">
.c-TmdbWizard {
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

	.is-danger {
		margin-left: 1rem;
	}
}
</style>
