import { apiRoot } from '@/myenv'
import axios from 'axios'

class SettingsService {
	async getSettings(): Promise<Settings> {
		const resp = await axios.get(`${apiRoot}settings`)
		return resp.data
	}

	async save(settings: Settings): Promise<Settings> {
		const saved = (await axios.put(`${apiRoot}settings`, settings)).data
		return saved
	}
}

export default new SettingsService()
