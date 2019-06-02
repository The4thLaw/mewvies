module.exports = {
	lintOnSave: false,

	devServer: {
		// Route requests to unknown URLs to the Spring Boot backend
		proxy: {
			'/movies': { target: 'http://localhost:16073/' },
			'/images': { target: 'http://localhost:16073/' }
		}
	},

	pluginOptions: {
		i18n: {
			locale: 'fr',
			fallbackLocale: 'en',
			localeDir: 'locales',
			enableInSFC: false
		},
		webpackBundleAnalyzer: {
			openAnalyzer: false
		}
	}
}
