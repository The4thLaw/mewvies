interface Movie {
	id: number
	localTitle: string
	originalTitle: string
	// TODO: add a sortTitle
	type: 'MOVIE' | 'TV'
	duration: number
	year: number
	medium: string
	originalVersion: boolean
	translated: boolean
	subtitled: boolean
	viewed: boolean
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
}
