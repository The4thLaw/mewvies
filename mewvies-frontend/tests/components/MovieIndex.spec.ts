import MovieIndex from '@/components/MovieIndex.vue'
import { useMovieStore } from '@/stores/movies'
import { createTestingPinia } from '@pinia/testing'
import { mount } from '@vue/test-utils'
import { describe, expect, test, vi } from 'vitest'

vi.mock('@/services/movie-service', async () => (await import('@/../tests/__mocks__/services')).movieServiceMock)

describe('MovieIndex.vue', () => {
	const movieStore = useMovieStore(createTestingPinia({createSpy: vi.fn}))

	test('Render the image list', async () => {
		const wrapper = mount(MovieIndex, {
			props: {
				type: 'image'
			}
		})
		await vi.waitUntil(() => movieStore.movieList.length)
		await nextTick()
		expect(wrapper.html()).toContain('c-MovieIndex__card-list')
		// The scrollable prevents testing more at this stage
	})
})
