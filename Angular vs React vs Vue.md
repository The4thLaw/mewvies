# Angular vs React vs Vue

|                            | Angular                    | React                    | Vue                                       |
|----------------------------|----------------------------|--------------------------|-------------------------------------------|
| Language                   | TypeScript                 | JSX                      | JavaScript<br>TypeScript (optional)  [^1] |
| Learning curve             | Medium                     | Hard                     | Easy                                      |
| View paradigm[^6]          | Templates                  | JSX                      | Templates<br>JSX (optional)               |
| Change detection[^4]       | Heavy, immutability[^13]   | Light, immutability[^13] | Light, Observers[^13]                     |
| Downloads (Feb 2019)[^7]   | 8.2M                       | 21.8M                    | 3.2M                                      |
| Stars (Feb 2019)           | 45,000                     | 124,000                  | 130,000                                   |
| Developer satisfaction[^8] | Bad, diminishing[^10]      | Good, rising[^11]        | Good, rising[^12]                         |
| Performance[^5]            | OK                         | Good                     | Best                                      |
| AOT Compilation            | Default on prod builds[^2] | Always[^8]               | Default with single-file components[^3]   |
| Tree-shaking               | Default on prod builds     | Yes                      | Default on prod builds                    |
| Most popular store         | NGRX (Redux)               | Redux                    | Vuex                                      |
| SSR                        | Yes                        | Yes                      | Yes                                       |
| Native                     | ?                          | React Native, stable     | Weex, incubator[^15][^14]                 |
| Unit tests                 | Karma + Jasmine            | ?                        | Jest                                      |
| e2e tests                  | Cypress                    | ?                        | Cyoress                                   |
| CLI Tools                  | Good                       | Medium                   | Good                                      |
| VS Code integration        | Good                       | Good                     | Good                                      |
| Support                    | Google                     | Facebook                 | Community                                 |

## Footnotes

[^1]: [Writing Single File Components (Vue Files) in Typescript: vue-class-component vs. Vue.extend](https://frontendsociety.com/writing-single-file-components-vue-files-in-typescript-vue-class-component-vs-vue-extend-c5c1d8e47b7)
[^2]: [Version 5.0.0 of Angular Now Available](https://blog.angular.io/version-5-0-0-of-angular-now-available-37e414935ced)
[^3]: [Vue.js - Pre-Compiling Templates](https://vuejs.org/v2/guide/deployment.html#Pre-Compiling-Templates)
[^4]: [Point of Vue: Angular is doomed, React is OK — We deserve better](https://medium.com/@vyaron/point-of-vue-angular-is-doomed-react-is-ok-we-deserve-better-fb60652a8cb4)
[^5]: [Why I left React for Vue](https://blog.sourcerer.io/why-you-should-leave-react-for-vue-and-never-use-it-again-5e274bef27c2)
[^6]: [Why React is better than Vue.js. And when](https://blog.cloudboost.io/why-react-is-better-than-vue-js-and-when-9545049652d8)
[^7]: [npm-stat: react, vue, angular, @angular/core](https://npm-stat.com/charts.html?package=react&package=vue&package=angular&package=%40angular%2Fcore&from=2017-01-01&to=2019-02-28)
[^8]: [Angular vs. React: Compilers](https://medium.jonasbandi.net/angular-vs-react-compilers-45b279a8f571)
[^9]: [State of JS 2018: Front-end Frameworks - Overview
](https://2018.stateofjs.com/front-end-frameworks/overview/)
[^10]: [State of JS 2018: Front-end Frameworks - Angular](https://2018.stateofjs.com/front-end-frameworks/angular/)
[^11]: [State of JS 2018: Front-end Frameworks - React](https://2018.stateofjs.com/front-end-frameworks/react/)
[^12]: [State of JS 2018: Front-end Frameworks - Vue](https://2018.stateofjs.com/front-end-frameworks/vuejs/)
[^13]: [Point of Vue — Part 2 — Facing Angular](https://medium.com/@vyaron/point-of-vue-part-2-facing-angular-e4e9ee65161d)
[^14]: [Weex](https://weex.apache.org/)
[^15]: [Vue.js - Comparison with Other Frameworks - Native Rendering](https://vuejs.org/v2/guide/comparison.html#Native-Rendering)
