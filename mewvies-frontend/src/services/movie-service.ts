import { apiRoot } from '@/myenv'
import axios from 'axios'

class MovieService {
	async findAll(): Promise<Movie[]> {
		const resp = await axios.get(`${apiRoot}movies`)
		return resp.data
	}

	delete(movie: Movie): Promise<void> {
		return axios.delete(`${apiRoot}movies/${movie.id}`)
	}
}

export default new MovieService()
