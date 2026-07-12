declare module 'color-contrast-checker' {
	class ColorContrastChecker {
		isLevelCustom: (c1: string, c2: string, r: number) => boolean
	}

	export = ColorContrastChecker
}
