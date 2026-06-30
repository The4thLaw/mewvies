import { useI18n } from 'vue-i18n'

export function minutesToHM(d?: number): string | undefined {
	if (d === undefined) {
		return undefined
	}

	const { t } = useI18n()

	const hours = Math.floor(d / 60)
	const minutes = d % 60
	let key = ''
	if (hours <= 0 && minutes > 0) {
		key = 'field.movie.duration.value.m'
	} else if (hours > 0 && minutes <= 0) {
		key = 'field.movie.duration.value.h'
	} else {
		key = 'field.movie.duration.value.hm'
	}
	return t(key, { hours: hours, minutes: minutes })
}
