<template>
  <div id="app">
    <nav id="nav">
      <!-- TODO: for the index pages, use child router links to that we preserve the search criteria between the two indexes -->
      <router-link to="/" :title="$t('nav.top.images')"><font-awesome-icon icon="film" /></router-link>
      <router-link to="/text" :title="$t('nav.top.text')"><font-awesome-icon icon="font" /></router-link>
      <router-link to="/movies/new" :title="$t('nav.top.add')"><font-awesome-icon icon="plus" /></router-link>
    </nav>
    <main id="main">
      <router-view/>
    </main>
  </div>
</template>

<style lang="less">
html, body {
  padding: 0;
  margin: 0;
  overflow: hidden;
}

#app {
  font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, Arial, sans-serif, "Apple Color Emoji", "Segoe UI Emoji", "Segoe UI Symbol"; 
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
  text-align: center;
  color: #2c3e50;
  display: flex;
  height: 100vh;
}

a {
  text-decoration: none;
  text-decoration-skip: ink;
  color: #393;
  &:hover {
    text-decoration: underline;
  }
}

#nav {
  padding: 0.25em;
  background: var(--backdrop-color, #ddd);
  transition: background-color 1s ease;
  display: flex;
  flex-direction: column;
  box-shadow: rgba(0, 0, 0, 0.5) 0 0 1em;
  font-size: 200%;
  a {
    display: block;
    padding: 0.5em;
    font-weight: bold;
    text-decoration: none;

    /* From https://css-tricks.com/methods-contrasting-text-backgrounds/ */
    filter: invert(1) grayscale(1) contrast(100);
    background: inherit;
    background-clip: text;
    color: transparent;

    /*&.router-link-exact-active {
      
    }*/
    svg {
      color: var(--backdrop-color, #ddd);
    }
  }
}

#main {
  padding: 1em;
  padding-left: 2em;
  overflow: auto;
  flex: 1;
}
</style>
