import { TMDB } from '@lorenzopant/tmdb'

export default new TMDB(import.meta.env.VITE_TMDB_API_KEY, {
	language: import.meta.env.VITE_TMDB_LANGUAGE
})
