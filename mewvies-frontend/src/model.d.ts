interface Movie {
	id: number
	localTitle: string
	sortTitle: string
	originalTitle: string
	groupingName?: string
	groupingNumber?: number
	orderString: string
	type: 'MOVIE' | 'TV'
	duration: number
	year: number
	medium: string
	originalVersion: boolean
	translated: boolean
	subtitled: boolean
	comment?: string
	loanedTo?: string
	loanDate?: Date
	coverUrl?: string
	coverDominantColor?: string
	coverSignificantColor?: string
	backdropUrl?: string
	backdropDominantColor?: string
	backdropSignificantColor?: string
	tmdbID?: number
	previous?: Movie
	next?: Movie
	version: number
}

interface Watcher {
	id: number
	name: string
	avatar: string
}

type WatcherList = Record<number, number[]>

interface Filters {
	title: string
	groupingName: string
	minDuration?: number
	maxDuration?: number
	minYear?: number
	maxYear?: number
	subtitled: boolean
	notViewed: boolean
	favourite: boolean
	mediumBD: boolean
	mediumDVD: boolean
	mediumDVDRip: boolean
	mediumFile: boolean
	movieType: string
}

type SettingsColorMode = 'auto' | 'light' | 'dark'

interface Settings {
	tmdbKey: string
	colorMode: SettingsColorMode
}
