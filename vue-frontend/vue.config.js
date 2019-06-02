module.exports = {
	lintOnSave: false,

	devServer: {
		// Route requests to unknown URLs to the Spring Boot backend
		proxy: 'http://localhost:16073/'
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
