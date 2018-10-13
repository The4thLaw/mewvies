<template>
  <div id="app">
    <div id="nav">
      <!-- TODO: for the index pages, use child router links to that we preserve the search criteria between the two indexes -->
      <router-link to="/">Images</router-link> |
      <router-link to="/text">Textual</router-link>
      <!-- TODO: add/edit pages based on https://laraveldaily.com/quick-start-laravel-5-5-vue-js-simple-crud-project/  -->
    </div>
    <router-view/>
  </div>
</template>

<style lang="less">
#app {
  font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, Arial, sans-serif, "Apple Color Emoji", "Segoe UI Emoji", "Segoe UI Symbol"; 
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
  text-align: center;
  color: #2c3e50;
}
#nav {
  padding: 30px;
  a {
    font-weight: bold;
    color: #2c3e50;
    &.router-link-exact-active {
      color: #42b983;
    }
  }
}
</style>
