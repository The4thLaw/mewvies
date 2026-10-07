import { TMDB, type Language, type VideoItem } from '@lorenzopant/tmdb'

export default new TMDB(import.meta.env.VITE_TMDB_API_KEY, {
	language: import.meta.env.VITE_TMDB_LANGUAGE
})

const imgLang = [import.meta.env.VITE_TMDB_LANGUAGE]
if (!import.meta.env.VITE_TMDB_LANGUAGE.startsWith('en')) {
	imgLang.push('en')
}
export const imageLanguages = imgLang

async function getTrailers(tmdb: TMDB, id: number, language: string) {
	const results = (await tmdb.movies.videos({ movie_id: id, language: language as Language })).results
	return results.filter((t) => t.type === 'Trailer' && t.site === 'YouTube')
}

interface Trailers {
	mainTrailer?: VideoItem
	otherTrailers?: VideoItem[]
}

export async function loadTrailers(tmdb: TMDB, movieId: number): Promise<Trailers> {
	const trailers = await getTrailers(tmdb, movieId, import.meta.env.VITE_TMDB_LANGUAGE)
	let elligibleTrailers = trailers

	if (import.meta.env.VITE_TMDB_LANGUAGE === 'fr') {
		// Try to filter only the VOST trailers
		elligibleTrailers = trailers.filter((t) => t.name.match(/.*vost.*/i))

		if (!elligibleTrailers.length) {
			// If there is no VOST, add all English as fallback and keep the French
			elligibleTrailers = trailers
			elligibleTrailers.push(...(await getTrailers(tmdb, movieId, 'en')))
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
