module.exports = {
  lintOnSave: false,

  devServer: {
    proxy: 'http://localhost:16073/'
  },

  pluginOptions: {
    i18n: {
      locale: 'fr',
      fallbackLocale: 'en',
      localeDir: 'locales',
      enableInSFC: false
    }
  }
}
