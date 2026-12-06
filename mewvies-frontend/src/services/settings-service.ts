import { apiRoot } from '@/myenv'
import axios from 'axios'

class SettingsService {
	async getSettings(): Promise<Settings> {
		return (await axios.get(`${apiRoot}settings`)).data
	}

	async save(settings: Settings): Promise<Settings> {
		return (await axios.put(`${apiRoot}settings`, settings)).data
	}
}

export default new SettingsService()
