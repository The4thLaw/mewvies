import { apiRoot } from '@/myenv'
import axios from 'axios'

class MovieService {
	async findAll(): Promise<Movie[]> {
		const resp = await axios.get(`${apiRoot}movies`)
		return resp.data
	}

	async findById(id: number): Promise<Movie> {
		return (await axios.get(`${apiRoot}movies/${id}`)).data
	}

	async save(movie: Partial<Movie>): Promise<number> {
		let saved: Movie
		if (movie.id) {
			saved = (await axios.put(`${apiRoot}movies/${movie.id}`, movie)).data
		} else {
			saved = (await axios.post(`${apiRoot}movies/`, movie)).data
		}
		return saved.id
	}

	delete(movie: Movie): Promise<void> {
		return axios.delete(`${apiRoot}movies/${movie.id}`)
	}
}

export default new MovieService()
