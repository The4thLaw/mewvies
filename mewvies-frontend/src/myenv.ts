import { version } from '../package.json'

function getDataWithDefault(key: string, defaultValue: string): string {
	const dataValue = document.body.dataset[key]
	return dataValue ?? defaultValue
}

// Configure the context root
let bodyContextRoot = getDataWithDefault('contextroot', import.meta.env.VITE_CONTEXT_ROOT_FALLBACK)
if (!bodyContextRoot.endsWith('/')) {
	bodyContextRoot += '/'
}
if (!bodyContextRoot.startsWith('/')) {
	bodyContextRoot = `/${bodyContextRoot}`
}
console.debug('Context root is', bodyContextRoot)
export const contextRoot = bodyContextRoot

// Configure the API root
const bodyApiRoot = getDataWithDefault('apiroot', import.meta.env.VITE_API_FALLBACK_ENDPOINT)
console.debug('API root is', bodyApiRoot)
export const apiRoot = bodyApiRoot

// Configure the locale
const bodyLocale = getDataWithDefault('applocale', import.meta.env.VITE_I18N_LOCALE)
console.debug('Locale is', bodyLocale)
export const locale = bodyLocale

// Extract the version and codename
export const appVersion = version
