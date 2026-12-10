import { movieList } from '@/../tests/__data__/movies'
import MovieCard from '@/components/MovieCard.vue'
import { useMovieStore } from '@/stores/movies'
import { createTestingPinia } from '@pinia/testing'
import { shallowMount } from '@vue/test-utils'
import { describe, expect, test, vi } from 'vitest'

vi.mock('@/services/movie-service', async () => (await import('@/../tests/__mocks__/services')).movieServiceMock)

describe('MovieCard.vue', () => {
	const movieStore = useMovieStore(createTestingPinia({createSpy: vi.fn}))

	test('Render a card', async () => {
		const wrapper = shallowMount(MovieCard, {
			props: {
				movie: movieList[0]!
			}
		})
		expect(wrapper.text()).toContain('Casino Royale')
		expect(wrapper.text()).toContain('2006')
		expect(wrapper.text()).toContain('"hours":2,"minutes":18')
	})
})
