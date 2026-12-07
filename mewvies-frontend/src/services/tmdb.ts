import { locale } from '@/myenv'
import { useSettingsStore } from '@/stores/settings'
import { TMDB, type Language, type VideoItem } from '@lorenzopant/tmdb'

const language = locale as Language

export function useTmdb() {
	const settingsStore = useSettingsStore()

	const tmdb = computed(() => new TMDB(settingsStore.settings.tmdbKey, {
		language
	}));

	async function getTrailers(id: number, language: string) {
		const results = (await tmdb.value.movies.videos({ movie_id: id, language: language as Language })).results
		return results.filter((t) => t.type === 'Trailer' && t.site === 'YouTube')
	}

	async function loadTrailers(movieId: number): Promise<Trailers> {
		const trailers = await getTrailers(movieId, language)
		let elligibleTrailers = trailers

		if (language === 'fr') {
			// Try to filter only the VOST trailers
			elligibleTrailers = trailers.filter((t) => t.name.toLowerCase().includes('vost'))

			if (!elligibleTrailers.length) {
				// If there is no VOST, add all English as fallback and keep the French
				elligibleTrailers = trailers
				elligibleTrailers.push(...(await getTrailers(movieId, 'en')))
			}
		}

		if (elligibleTrailers.length) {
			elligibleTrailers = elligibleTrailers.sort((t1, t2) => t1.published_at.localeCompare(t2.published_at))
			return {
				mainTrailer: elligibleTrailers[0],
				otherTrailers: elligibleTrailers.slice(1)
			}
		}
		return {}
	}

	return {api: tmdb, loadTrailers}
}

const imgLang = [language]
if (!language.startsWith('en')) {
	imgLang.push('en')
}
export const imageLanguages = imgLang

interface Trailers {
	mainTrailer?: VideoItem
	otherTrailers?: VideoItem[]
}

