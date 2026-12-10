import MovieEdit from '@/pages/MovieEdit.vue'
import { useMovieStore } from '@/stores/movies'
import { createTestingPinia } from '@pinia/testing'
import { mount } from '@vue/test-utils'
import { describe, expect, test, vi } from 'vitest'

vi.mock('vue-router', () => ({
	useRoute: () => ({ params: { id: 1 } }),
	useRouter: vi.fn(),
}))

vi.mock('@/services/movie-service', async () => (await import('@/../tests/__mocks__/services')).movieServiceMock)

describe('MovieEdit.vue', () => {
	const movieStore = useMovieStore(createTestingPinia({createSpy: vi.fn}))

	test('Render a movie', async () => {
		const wrapper = mount(MovieEdit)
		await vi.waitUntil(() => movieStore.movieList.length)
		await nextTick()
		expect(wrapper.html()).toContain('007')
		// Unfortunately the value for b-input doesn't show so we can't test much
	})
})
