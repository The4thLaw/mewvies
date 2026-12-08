import MovieDetails from '@/pages/MovieDetails.vue'
import { useMovieStore } from '@/stores/movies'
import { createTestingPinia } from '@pinia/testing'
import { mount } from '@vue/test-utils'
import { describe, expect, test, vi } from 'vitest'

// TODO: https://stackoverflow.com/questions/74814137/how-to-set-up-mocks-for-a-test-in-a-separate-file-with-vitest-jest-and-testing-l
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

vi.mock('@/services/movie-service', () => {
	return {
		default: {
			async findAll(): Promise<Movie[]> {
				return Promise.resolve([// TODO: extract this to test data
								{
									id: 13,
									localTitle: 'Aliens: le Retour',
									originalTitle: 'Aliens'
								} as Movie])
			}
		}
	}
})

vi.mock('@unhead/vue', () => ({
	useHead: vi.fn()
}))

vi.mock('vue-router', () => ({
	useRoute: () => ({ params: { id: 13 } }),
	useRouter: vi.fn(),
	onBeforeRouteLeave: vi.fn()
}))

describe('MovieDetails.vue', () => {
	const movieStore = useMovieStore(createTestingPinia({createSpy: vi.fn}))

	test('Render a movie', async () => {
		const wrapper = mount(MovieDetails)
		await vi.waitUntil(() => movieStore.movieList.length)
		await nextTick()
		expect(wrapper.text()).toContain('Aliens')
		// TODO: add more assertions
	})
})
