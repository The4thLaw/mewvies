import { movieList } from '@/../tests/__data__/movies'

export const movieServiceMock = {
	default: {
		async findById(id: number): Promise<Movie | undefined> {
			return Promise.resolve(movieList.find(m => m.id === id))
		},

		async findAll(): Promise<Movie[]> {
			return Promise.resolve(movieList)
		}
	}
}

