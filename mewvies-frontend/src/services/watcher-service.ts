import { apiRoot } from '@/myenv'
import axios from 'axios'

class WatcherService {
	async findAll(): Promise<Watcher[]> {
		const resp = await axios.get(`${apiRoot}watchers`)
		return resp.data
	}

	async findById(id: number): Promise<Watcher> {
		return (await axios.get(`${apiRoot}watchers/${id}`)).data
	}

	async save(watcher: Partial<Watcher>): Promise<number> {
		let saved: Watcher
		if (watcher.id) {
			saved = (await axios.put(`${apiRoot}watchers/${watcher.id}`, watcher)).data
		} else {
			saved = (await axios.post(`${apiRoot}watchers/`, watcher)).data
		}
		return saved.id
	}

	delete(watcher: Watcher): Promise<void> {
		return axios.delete(`${apiRoot}watchers/${watcher.id}`)
	}
}

export default new WatcherService()
