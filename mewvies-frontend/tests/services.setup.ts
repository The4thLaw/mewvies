import { vi } from 'vitest'
import { movieList } from './__data__/movies'

vi.mock('@/services/movie-service', () => {
	return {
		default: {
			async findById(id: number): Promise<Movie | undefined> {
				return Promise.resolve(movieList.find(m => m.id === id))
			},

			async findAll(): Promise<Movie[]> {
				return Promise.resolve(movieList)
			}
		}
	}
})

vi.mock('@/services/settings-service', () => {
	return {
		default: {
			async getSettings(): Promise<Settings> {
				return Promise.resolve({
					tmdbKey: '',
					colorMode: 'auto'
				})
			},

			async save(settings: Settings): Promise<Settings> {
				return Promise.resolve(settings)
			}
		}
	}
})
