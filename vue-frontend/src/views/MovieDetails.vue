<template>
    <span>Hello world</span>
</template>

<script>
export default {
    name: 'MovieDetails',

    created () {
        // fetch the data when the view is created and the data is
        // already being observed
        this.fetchData()
    },
    watch: {
        // call again the method if the route changes
        '$route': 'fetchData'
    },
    methods: {
        fetchData () {
            alert(JSON.stringify(this.$store.state.movies));
        }
    }
}
</script>
