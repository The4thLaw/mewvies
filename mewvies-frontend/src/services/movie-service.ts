import { apiRoot } from '@/myenv'
import axios from 'axios'

class MovieService {
	async findAll(): Promise<Movie[]> {
		const resp = await axios.get(`${apiRoot}movies`)
		return resp.data
	}
}

export default new MovieService()
