import { minutesToHM } from '@/helpers/time'
import { describe, expect, test } from 'vitest'

describe('minutesToHM', () => {
	test('Test with minutes', () => {
		expect(minutesToHM(45)).toEqual(JSON.stringify({
			key: 'field.movie.duration.value.m',
			hours: 0,
			minutes: 45
		}))
	})

	test('Test with hours', () => {
		expect(minutesToHM(180)).toEqual(JSON.stringify({
			key: 'field.movie.duration.value.h',
			hours: 3,
			minutes: 0
		}))
	})

	test('Test with hours and minutes', () => {
		expect(minutesToHM(123)).toEqual(JSON.stringify({
			key: 'field.movie.duration.value.hm',
			hours: 2,
			minutes: 3
		}))
	})
})

