import movieService from '@/services/movie-service'
import axios from 'axios'
import { describe, expect, test, vi } from 'vitest'

vi.mock('axios', () => ({
	default: {
		get: () => Promise.resolve({data: {}}),
		// eslint-disable-next-line @typescript-eslint/no-explicit-any
		post: (url: string, data: any) => Promise.resolve({data}),
		// eslint-disable-next-line @typescript-eslint/no-explicit-any
		put: (url: string, data: any) => Promise.resolve({data}),
		delete: () => Promise.resolve({data: {}}),
	}
}))

describe('MovieService', () => {
	test('findAll', () => {
		const axiosGet = vi.spyOn(axios, 'get')
		movieService.findAll()
		expect(axiosGet).toHaveBeenCalledWith('/api/movies')
	})

	test('findById', () => {
		const axiosGet = vi.spyOn(axios, 'get')
		movieService.findById(42)
		expect(axiosGet).toHaveBeenCalledWith('/api/movies/42')
	})

	test('save(new)', () => {
		const axiosPost = vi.spyOn(axios, 'post')
		movieService.save({})
		expect(axiosPost).toHaveBeenCalledWith('/api/movies/', {})
	})

	test('save(update)', () => {
		const axiosPut = vi.spyOn(axios, 'put')
		movieService.save({ id: 42 })
		expect(axiosPut).toHaveBeenCalledWith('/api/movies/42', { id: 42 })
	})
})
