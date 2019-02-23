import { version } from '../package.json'

// Configure the API root
var bodyApiRoot = document.body.dataset.apiroot
if (bodyApiRoot === undefined) {
  bodyApiRoot = process.env.VUE_APP_API_FALLBACK_ENDPOINT
}
console.log('API root is', bodyApiRoot)
export const apiRoot = bodyApiRoot

// Configure the Context root
var bodyContextRoot = document.body.dataset.contextroot
if (bodyContextRoot === undefined) {
  bodyContextRoot = process.env.BASE_URL
}
console.log('Context root is', bodyContextRoot)
export const contextRoot = bodyContextRoot

console.log('Application version is', version)
export const appVersion = version
