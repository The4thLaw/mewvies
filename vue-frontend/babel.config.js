module.exports = {
	plugins: ['lodash'],
	presets: [
		// The following already sets 'modules' to 'false', letting Webpack 4+ tree-shake things like lodash
		// without interference from babel
		'@vue/app'
	]
}
