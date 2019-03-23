# Angular vs React vs Vue

|                            | Angular                    | React                    | Vue                                       |
|----------------------------|----------------------------|--------------------------|-------------------------------------------|
| Language                   | TypeScript                 | JSX                      | JavaScript<br>TypeScript (optional)  <sup>[1]</sup> |
| Learning curve             | Medium                     | Hard                     | Easy                                      |
| View paradigm<sup>[6]</sup>          | Templates                  | JSX                      | Templates<br>JSX (optional)               |
| Change detection<sup>[4]</sup>       | Heavy, immutability<sup>[13]</sup>   | Light, immutability<sup>[13]</sup> | Light, Observers<sup>[13]</sup>                     |
| Downloads (Feb 2019)<sup>[7]</sup>   | 8.2M                       | 21.8M                    | 3.2M                                      |
| Stars (Feb 2019)           | 45,000                     | 124,000                  | 130,000                                   |
| Developer satisfaction<sup>[8]</sup> | Bad, diminishing<sup>[10]</sup>      | Good, rising<sup>[11]</sup>        | Good, rising<sup>[12]</sup>                         |
| Performance<sup>[5]</sup>            | OK                         | Good                     | Best                                      |
| AOT Compilation            | Default on prod builds<sup>[2]</sup> | Always<sup>[8]</sup>               | Default with single-file components<sup>[3]</sup>   |
| Tree-shaking               | Default on prod builds     | Yes                      | Default on prod builds                    |
| Most popular store         | NGRX (Redux)               | Redux                    | Vuex                                      |
| SSR                        | Yes                        | Yes                      | Yes                                       |
| Native                     | ?                          | React Native, stable     | Weex, incubator<sup>[15]</sup><sup>[14]</sup>                 |
| Unit tests                 | Karma + Jasmine            | ?                        | Jest                                      |
| e2e tests                  | Cypress                    | ?                        | Cypress                                   |
| CLI Tools                  | Good                       | Medium                   | Good                                      |
| VS Code integration        | Good                       | Good                     | Good                                      |
| Support                    | Google                     | Facebook                 | Community                                 |

## References

- <sup>[1]</sup> [Writing Single File Components (Vue Files) in Typescript: vue-class-component vs. Vue.extend](https://frontendsociety.com/writing-single-file-components-vue-files-in-typescript-vue-class-component-vs-vue-extend-c5c1d8e47b7)
- <sup>[2]</sup> [Version 5.0.0 of Angular Now Available](https://blog.angular.io/version-5-0-0-of-angular-now-available-37e414935ced)
- <sup>[3]</sup> [Vue.js - Pre-Compiling Templates](https://vuejs.org/v2/guide/deployment.html#Pre-Compiling-Templates)
- <sup>[4]</sup> [Point of Vue: Angular is doomed, React is OK — We deserve better](https://medium.com/@vyaron/point-of-vue-angular-is-doomed-react-is-ok-we-deserve-better-fb60652a8cb4)
- <sup>[5]</sup> [Why I left React for Vue](https://blog.sourcerer.io/why-you-should-leave-react-for-vue-and-never-use-it-again-5e274bef27c2)
- <sup>[6]</sup> [Why React is better than Vue.js. And when](https://blog.cloudboost.io/why-react-is-better-than-vue-js-and-when-9545049652d8)
- <sup>[7]</sup> [npm-stat: react, vue, angular, @angular/core](https://npm-stat.com/charts.html?package=react&package=vue&package=angular&package=%40angular%2Fcore&from=2017-01-01&to=2019-02-28)
- <sup>[8]</sup> [Angular vs. React: Compilers](https://medium.jonasbandi.net/angular-vs-react-compilers-45b279a8f571)
- <sup>[9]</sup> [State of JS 2018: Front-end Frameworks - Overview
](https://2018.stateofjs.com/front-end-frameworks/overview/)
- <sup>[10]</sup> [State of JS 2018: Front-end Frameworks - Angular](https://2018.stateofjs.com/front-end-frameworks/angular/)
- <sup>[11]</sup> [State of JS 2018: Front-end Frameworks - React](https://2018.stateofjs.com/front-end-frameworks/react/)
- <sup>[12]</sup> [State of JS 2018: Front-end Frameworks - Vue](https://2018.stateofjs.com/front-end-frameworks/vuejs/)
- <sup>[13]</sup> [Point of Vue — Part 2 — Facing Angular](https://medium.com/@vyaron/point-of-vue-part-2-facing-angular-e4e9ee65161d)
- <sup>[14]</sup> [Weex](https://weex.apache.org/)
- <sup>[15]</sup> [Vue.js - Comparison with Other Frameworks - Native Rendering](https://vuejs.org/v2/guide/comparison.html#Native-Rendering)
