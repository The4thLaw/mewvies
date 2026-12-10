import MovieDetails from '@/pages/MovieDetails.vue'
import { useMovieStore } from '@/stores/movies'
import { createTestingPinia } from '@pinia/testing'
import { shallowMount } from '@vue/test-utils'
import { describe, expect, test, vi } from 'vitest'

vi.mock('vue-router', () => ({
	useRoute: () => ({ params: { id: 1 } }),
	useRouter: vi.fn(),
	onBeforeRouteLeave: vi.fn()
}))

vi.mock('@/services/movie-service', async () => (await import('@/../tests/__mocks__/services')).movieServiceMock)

describe('MovieDetails.vue', () => {
	const movieStore = useMovieStore(createTestingPinia({ createSpy: vi.fn }))


	test('Render a movie', async () => {
		const wrapper = shallowMount(MovieDetails)
		await vi.waitUntil(() => movieStore.movieList.length)
		await nextTick()
		expect(wrapper.text()).toContain('Casino Royale')
		expect(wrapper.text()).toContain('007')
		expect(wrapper.text()).toContain('2006')
		expect(wrapper.text()).toContain('"hours":2')
		expect(wrapper.text()).toContain('"minutes":18')
		expect(wrapper.find('figure > img').exists()).toBeTruthy()
	})
})
