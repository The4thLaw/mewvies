import movieService from '@/services/movie-service'
import axios from 'axios'
import { describe, expect, test, vi } from 'vitest'

vi.mock('axios', () => ({
	default: {
		get: () => Promise.resolve({data: {}})
	}
}))

describe('MovieService', () => {
	test('findAll', () => {
		const axiosGet = vi.spyOn(axios, 'get')
		movieService.findAll()
		expect(axiosGet).toHaveBeenCalledWith('/api/movies')
	})
})
