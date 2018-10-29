<template>
    <div>
        <div class="v-MovieIndex__actions">
            <span v-on:click="showFilters =! showFilters">Toggle filters</span>
        </div>
        <div class="v-MovieIndex__filters" v-if="showFilters">
            <div class="v-MovieIndex__filter">
                Titre:
                <input type="text" v-model="filters.title">
            </div>
            <div class="v-MovieIndex__filter">
                Année:
                <input type="number" v-model="filters.year">
            </div>
            <div class="v-MovieIndex__filter">
                Durée minimale:
                <input type="number" v-model="filters.minDuration">
            </div>
            <div class="v-MovieIndex__filter">
                Durée maximale:
                <input type="number" v-model="filters.maxDuration">
            </div>
            <div class="v-MovieIndex__filter">
                <label for="filters-subs">
                    <input type="checkbox" id="filter-subs-any" v-model="filters.subtitled">
                    Sous-titré
                </label>
            </div>
            <!-- TODO: Add filters for type, remove for year -->
        </div>
        <div class="v-MovieIndex__card-list" v-if="type === 'image'">
            <MovieCard v-for="movie in filteredMovieList" v-bind:key="movie.id" v-bind:movie="movie" />
        </div>
        <div class="v-MovieIndex__text-list" v-if="type === 'text'">
            <ul>
                <MovieListItem v-for="movie in filteredMovieList" v-bind:key="movie.id" v-bind:movie="movie" />
            </ul>
        </div>
    </div>
</template>

<script>
import MovieCard from '@/components/MovieCard.vue'
import MovieListItem from '@/components/MovieListItem.vue'
import {mapState} from 'vuex'

export default {
    name: 'MovieIndex',
    components: {
        MovieCard,
        MovieListItem
    },
    props: {
        type: {
            type: String,
            required: true,
            validator(value) {
                return ['image', 'text'].indexOf(value) !== -1;
            }
        }
    },

    computed: {
        filteredMovieList22() {
            // TODO: sort this list
            return this.movies.data.filter(movie => {
                if (this.filters.title &&
                        !(movie.localTitle.search(new RegExp(this.filters.title, 'i')) >= 0 ||
                        movie.originalTitle.search(new RegExp(this.filters.title, 'i')) >= 0 )) {
                    return false;
                }
                if (this.filters.minDuration && this.filters.minDuration > movie.duration) {
                    return false; 
                }
                if (this.filters.maxDuration && this.filters.maxDuration < movie.duration) {
                    return false; 
                }
                if (this.filters.year && this.filters.year != movie.year) {
                    return false;
                }
                if (this.filters.subtitled && !movie.subtitled) {
                    return false;
                }
                return true;
            })
        },
        // See https://vuex.vuejs.org/guide/state.html#object-spread-operator
        ...mapState({
            movies: state => state.movies,
            filteredMovieList(state) {
            // TODO: sort this list
            return state.movies.data.filter(movie => {
                if (this.filters.title &&
                        !(movie.localTitle.search(new RegExp(this.filters.title, 'i')) >= 0 ||
                        movie.originalTitle.search(new RegExp(this.filters.title, 'i')) >= 0 )) {
                    return false;
                }
                if (this.filters.minDuration && this.filters.minDuration > movie.duration) {
                    return false; 
                }
                if (this.filters.maxDuration && this.filters.maxDuration < movie.duration) {
                    return false; 
                }
                if (this.filters.year && this.filters.year != movie.year) {
                    return false;
                }
                if (this.filters.subtitled && !movie.subtitled) {
                    return false;
                }
                return true;
            })
        },
        }),
        filteredMovieList222() {
            return this.$store.movies;
        }
    },

    beforeMount() {
        this.$store.dispatch('loadMovies')
    },

    data() {
        return {
            showFilters: true,

            filters: {
                title: '',
                year: '',
                minDuration: '',
                maxDuration: '',
                subtitled: false
            },

            moviesOld:
            // Generated from http://jsfiddle.net/u2sLvyn0/1/
            [{"id":1,"localTitle":"Intelligent Frozen Soap","originalTitle":"Ergonomic Concrete Chair","duration":112,"year":2005,"medium":"AVI","originalVersion":false,"translated":true,"subtitled":false,"thumbnail":"https://picsum.photos/110/160?image=0","cover":"https://picsum.photos/400/600?image=0"},{"id":2,"localTitle":"Handmade Rubber Car","originalTitle":"Intelligent Steel Towels","duration":98,"year":2002,"medium":"DVD","originalVersion":true,"translated":true,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=1","cover":"https://picsum.photos/400/600?image=1"},{"id":3,"localTitle":"Handcrafted Concrete Towels","originalTitle":"Refined Steel Shoes","duration":140,"year":1976,"medium":"AVI","originalVersion":false,"translated":true,"subtitled":false,"thumbnail":"https://picsum.photos/110/160?image=2","cover":"https://picsum.photos/400/600?image=2"},{"id":4,"localTitle":"Incredible Plastic Pants","originalTitle":"Fantastic Fresh Pizza","duration":137,"year":2008,"medium":"DVD","originalVersion":true,"translated":true,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=3","cover":"https://picsum.photos/400/600?image=3"},{"id":5,"localTitle":"Sleek Granite Ball","originalTitle":"Generic Fresh Pants","duration":92,"year":1973,"medium":"Blu-Ray","originalVersion":true,"translated":false,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=4","cover":"https://picsum.photos/400/600?image=4"},{"id":6,"localTitle":"Practical Frozen Hat","originalTitle":"Practical Concrete Keyboard","duration":148,"year":1973,"medium":"AVI","originalVersion":true,"translated":false,"subtitled":false,"thumbnail":"https://picsum.photos/110/160?image=5","cover":"https://picsum.photos/400/600?image=5"},{"id":7,"localTitle":"Handcrafted Plastic Bacon","originalTitle":"Gorgeous Metal Car","duration":71,"year":2013,"medium":"DVD","originalVersion":true,"translated":true,"subtitled":false,"thumbnail":"https://picsum.photos/110/160?image=6","cover":"https://picsum.photos/400/600?image=6"},{"id":8,"localTitle":"Licensed Metal Chips","originalTitle":"Tasty Metal Table","duration":124,"year":2012,"medium":"AVI","originalVersion":true,"translated":false,"subtitled":false,"thumbnail":"https://picsum.photos/110/160?image=7","cover":"https://picsum.photos/400/600?image=7"},{"id":9,"localTitle":"Incredible Metal Table","originalTitle":"Awesome Cotton Chips","duration":119,"year":2000,"medium":"AVI","originalVersion":true,"translated":false,"subtitled":false,"thumbnail":"https://picsum.photos/110/160?image=8","cover":"https://picsum.photos/400/600?image=8"},{"id":10,"localTitle":"Rustic Plastic Computer","originalTitle":"Small Concrete Keyboard","duration":110,"year":1989,"medium":"Blu-Ray","originalVersion":false,"translated":true,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=9","cover":"https://picsum.photos/400/600?image=9"},{"id":11,"localTitle":"Handcrafted Granite Towels","originalTitle":"Fantastic Steel Soap","duration":112,"year":1980,"medium":"DVD","originalVersion":true,"translated":true,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=10","cover":"https://picsum.photos/400/600?image=10"},{"id":12,"localTitle":"Handcrafted Steel Towels","originalTitle":"Practical Wooden Ball","duration":120,"year":1970,"medium":"AVI","originalVersion":false,"translated":false,"subtitled":false,"thumbnail":"https://picsum.photos/110/160?image=11","cover":"https://picsum.photos/400/600?image=11"},{"id":13,"localTitle":"Incredible Granite Soap","originalTitle":"Handmade Wooden Bike","duration":156,"year":1994,"medium":"AVI","originalVersion":false,"translated":false,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=12","cover":"https://picsum.photos/400/600?image=12"},{"id":14,"localTitle":"Small Frozen Pants","originalTitle":"Unbranded Metal Towels","duration":122,"year":2000,"medium":"AVI","originalVersion":false,"translated":true,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=13","cover":"https://picsum.photos/400/600?image=13"},{"id":15,"localTitle":"Unbranded Soft Bike","originalTitle":"Rustic Concrete Table","duration":101,"year":2014,"medium":"AVI","originalVersion":false,"translated":false,"subtitled":false,"thumbnail":"https://picsum.photos/110/160?image=14","cover":"https://picsum.photos/400/600?image=14"},{"id":16,"localTitle":"Handcrafted Granite Sausages","originalTitle":"Rustic Plastic Keyboard","duration":129,"year":1990,"medium":"AVI","originalVersion":true,"translated":false,"subtitled":false,"thumbnail":"https://picsum.photos/110/160?image=15","cover":"https://picsum.photos/400/600?image=15"},{"id":17,"localTitle":"Sleek Soft Fish","originalTitle":"Practical Granite Pizza","duration":151,"year":1996,"medium":"AVI","originalVersion":false,"translated":false,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=16","cover":"https://picsum.photos/400/600?image=16"},{"id":18,"localTitle":"Refined Metal Salad","originalTitle":"Unbranded Metal Mouse","duration":107,"year":1976,"medium":"DVD","originalVersion":false,"translated":false,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=17","cover":"https://picsum.photos/400/600?image=17"},{"id":19,"localTitle":"Practical Metal Towels","originalTitle":"Handmade Cotton Table","duration":103,"year":1995,"medium":"Blu-Ray","originalVersion":true,"translated":false,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=18","cover":"https://picsum.photos/400/600?image=18"},{"id":20,"localTitle":"Incredible Metal Fish","originalTitle":"Licensed Metal Computer","duration":70,"year":1977,"medium":"AVI","originalVersion":true,"translated":false,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=19","cover":"https://picsum.photos/400/600?image=19"},{"id":21,"localTitle":"Handcrafted Fresh Chips","originalTitle":"Practical Concrete Car","duration":110,"year":2005,"medium":"DVD","originalVersion":false,"translated":false,"subtitled":false,"thumbnail":"https://picsum.photos/110/160?image=20","cover":"https://picsum.photos/400/600?image=20"},{"id":22,"localTitle":"Practical Fresh Bacon","originalTitle":"Intelligent Frozen Shirt","duration":74,"year":2002,"medium":"DVD","originalVersion":true,"translated":true,"subtitled":false,"thumbnail":"https://picsum.photos/110/160?image=21","cover":"https://picsum.photos/400/600?image=21"},{"id":23,"localTitle":"Gorgeous Granite Cheese","originalTitle":"Awesome Cotton Shirt","duration":72,"year":1986,"medium":"Blu-Ray","originalVersion":true,"translated":false,"subtitled":false,"thumbnail":"https://picsum.photos/110/160?image=22","cover":"https://picsum.photos/400/600?image=22"},{"id":24,"localTitle":"Small Steel Chips","originalTitle":"Small Granite Pants","duration":159,"year":1982,"medium":"AVI","originalVersion":false,"translated":false,"subtitled":false,"thumbnail":"https://picsum.photos/110/160?image=23","cover":"https://picsum.photos/400/600?image=23"},{"id":25,"localTitle":"Handmade Wooden Bike","originalTitle":"Licensed Granite Table","duration":65,"year":1991,"medium":"AVI","originalVersion":false,"translated":true,"subtitled":false,"thumbnail":"https://picsum.photos/110/160?image=24","cover":"https://picsum.photos/400/600?image=24"},{"id":26,"localTitle":"Unbranded Metal Salad","originalTitle":"Tasty Metal Hat","duration":108,"year":2016,"medium":"DVD","originalVersion":false,"translated":false,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=25","cover":"https://picsum.photos/400/600?image=25"},{"id":27,"localTitle":"Practical Metal Chips","originalTitle":"Refined Frozen Mouse","duration":68,"year":1979,"medium":"DVD","originalVersion":false,"translated":true,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=26","cover":"https://picsum.photos/400/600?image=26"},{"id":28,"localTitle":"Licensed Concrete Bacon","originalTitle":"Handmade Fresh Chips","duration":63,"year":1974,"medium":"AVI","originalVersion":false,"translated":true,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=27","cover":"https://picsum.photos/400/600?image=27"},{"id":29,"localTitle":"Unbranded Frozen Pizza","originalTitle":"Small Soft Fish","duration":70,"year":1980,"medium":"AVI","originalVersion":false,"translated":false,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=28","cover":"https://picsum.photos/400/600?image=28"},{"id":30,"localTitle":"Handmade Metal Fish","originalTitle":"Refined Granite Pizza","duration":101,"year":1975,"medium":"DVD","originalVersion":true,"translated":true,"subtitled":false,"thumbnail":"https://picsum.photos/110/160?image=29","cover":"https://picsum.photos/400/600?image=29"},{"id":31,"localTitle":"Gorgeous Plastic Shirt","originalTitle":"Incredible Cotton Soap","duration":133,"year":2002,"medium":"Blu-Ray","originalVersion":true,"translated":true,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=30","cover":"https://picsum.photos/400/600?image=30"},{"id":32,"localTitle":"Rustic Fresh Salad","originalTitle":"Sleek Frozen Cheese","duration":87,"year":1997,"medium":"AVI","originalVersion":false,"translated":true,"subtitled":false,"thumbnail":"https://picsum.photos/110/160?image=31","cover":"https://picsum.photos/400/600?image=31"},{"id":33,"localTitle":"Small Plastic Pants","originalTitle":"Refined Fresh Towels","duration":142,"year":2008,"medium":"DVD","originalVersion":true,"translated":true,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=32","cover":"https://picsum.photos/400/600?image=32"},{"id":34,"localTitle":"Refined Soft Sausages","originalTitle":"Licensed Metal Pants","duration":124,"year":1988,"medium":"AVI","originalVersion":false,"translated":false,"subtitled":false,"thumbnail":"https://picsum.photos/110/160?image=33","cover":"https://picsum.photos/400/600?image=33"},{"id":35,"localTitle":"Incredible Wooden Ball","originalTitle":"Small Plastic Pizza","duration":97,"year":1984,"medium":"AVI","originalVersion":true,"translated":false,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=34","cover":"https://picsum.photos/400/600?image=34"},{"id":36,"localTitle":"Licensed Wooden Fish","originalTitle":"Tasty Fresh Pants","duration":155,"year":2003,"medium":"Blu-Ray","originalVersion":true,"translated":false,"subtitled":false,"thumbnail":"https://picsum.photos/110/160?image=35","cover":"https://picsum.photos/400/600?image=35"},{"id":37,"localTitle":"Licensed Fresh Salad","originalTitle":"Practical Soft Hat","duration":63,"year":2011,"medium":"Blu-Ray","originalVersion":false,"translated":true,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=36","cover":"https://picsum.photos/400/600?image=36"},{"id":38,"localTitle":"Small Fresh Chicken","originalTitle":"Generic Steel Tuna","duration":158,"year":1994,"medium":"AVI","originalVersion":false,"translated":true,"subtitled":false,"thumbnail":"https://picsum.photos/110/160?image=37","cover":"https://picsum.photos/400/600?image=37"},{"id":39,"localTitle":"Handcrafted Frozen Hat","originalTitle":"Gorgeous Plastic Bike","duration":108,"year":1997,"medium":"DVD","originalVersion":false,"translated":false,"subtitled":false,"thumbnail":"https://picsum.photos/110/160?image=38","cover":"https://picsum.photos/400/600?image=38"},{"id":40,"localTitle":"Tasty Wooden Car","originalTitle":"Handmade Wooden Hat","duration":94,"year":2006,"medium":"AVI","originalVersion":true,"translated":false,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=39","cover":"https://picsum.photos/400/600?image=39"},{"id":41,"localTitle":"Refined Soft Car","originalTitle":"Tasty Rubber Shoes","duration":137,"year":2000,"medium":"AVI","originalVersion":true,"translated":true,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=40","cover":"https://picsum.photos/400/600?image=40"},{"id":42,"localTitle":"Licensed Soft Chips","originalTitle":"Handmade Frozen Keyboard","duration":155,"year":2003,"medium":"DVD","originalVersion":false,"translated":true,"subtitled":false,"thumbnail":"https://picsum.photos/110/160?image=41","cover":"https://picsum.photos/400/600?image=41"},{"id":43,"localTitle":"Rustic Fresh Chicken","originalTitle":"Tasty Rubber Towels","duration":130,"year":1985,"medium":"DVD","originalVersion":true,"translated":false,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=42","cover":"https://picsum.photos/400/600?image=42"},{"id":44,"localTitle":"Intelligent Rubber Shirt","originalTitle":"Generic Steel Salad","duration":89,"year":2009,"medium":"DVD","originalVersion":true,"translated":true,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=43","cover":"https://picsum.photos/400/600?image=43"},{"id":45,"localTitle":"Refined Fresh Gloves","originalTitle":"Fantastic Concrete Table","duration":73,"year":1977,"medium":"DVD","originalVersion":false,"translated":false,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=44","cover":"https://picsum.photos/400/600?image=44"},{"id":46,"localTitle":"Handcrafted Metal Chair","originalTitle":"Incredible Cotton Computer","duration":73,"year":2009,"medium":"DVD","originalVersion":false,"translated":false,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=45","cover":"https://picsum.photos/400/600?image=45"},{"id":47,"localTitle":"Ergonomic Fresh Tuna","originalTitle":"Handmade Concrete Ball","duration":112,"year":2000,"medium":"DVD","originalVersion":false,"translated":false,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=46","cover":"https://picsum.photos/400/600?image=46"},{"id":48,"localTitle":"Unbranded Concrete Towels","originalTitle":"Incredible Soft Chips","duration":104,"year":1989,"medium":"AVI","originalVersion":true,"translated":false,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=47","cover":"https://picsum.photos/400/600?image=47"},{"id":49,"localTitle":"Practical Frozen Sausages","originalTitle":"Licensed Fresh Table","duration":109,"year":2014,"medium":"AVI","originalVersion":false,"translated":false,"subtitled":false,"thumbnail":"https://picsum.photos/110/160?image=48","cover":"https://picsum.photos/400/600?image=48"},{"id":50,"localTitle":"Rustic Granite Keyboard","originalTitle":"Sleek Cotton Ball","duration":135,"year":2016,"medium":"Blu-Ray","originalVersion":true,"translated":false,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=49","cover":"https://picsum.photos/400/600?image=49"},{"id":51,"localTitle":"Small Granite Gloves","originalTitle":"Tasty Concrete Chair","duration":76,"year":1982,"medium":"AVI","originalVersion":false,"translated":false,"subtitled":false,"thumbnail":"https://picsum.photos/110/160?image=50","cover":"https://picsum.photos/400/600?image=50"},{"id":52,"localTitle":"Practical Frozen Gloves","originalTitle":"Practical Concrete Chicken","duration":145,"year":2014,"medium":"Blu-Ray","originalVersion":true,"translated":false,"subtitled":false,"thumbnail":"https://picsum.photos/110/160?image=51","cover":"https://picsum.photos/400/600?image=51"},{"id":53,"localTitle":"Incredible Metal Chicken","originalTitle":"Intelligent Cotton Salad","duration":124,"year":2003,"medium":"Blu-Ray","originalVersion":true,"translated":false,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=52","cover":"https://picsum.photos/400/600?image=52"},{"id":54,"localTitle":"Ergonomic Plastic Pants","originalTitle":"Handmade Fresh Keyboard","duration":138,"year":1995,"medium":"AVI","originalVersion":true,"translated":false,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=53","cover":"https://picsum.photos/400/600?image=53"},{"id":55,"localTitle":"Intelligent Wooden Chicken","originalTitle":"Licensed Frozen Cheese","duration":91,"year":2002,"medium":"DVD","originalVersion":false,"translated":false,"subtitled":false,"thumbnail":"https://picsum.photos/110/160?image=54","cover":"https://picsum.photos/400/600?image=54"},{"id":56,"localTitle":"Small Concrete Mouse","originalTitle":"Rustic Cotton Tuna","duration":137,"year":2008,"medium":"Blu-Ray","originalVersion":true,"translated":false,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=55","cover":"https://picsum.photos/400/600?image=55"},{"id":57,"localTitle":"Unbranded Concrete Cheese","originalTitle":"Awesome Soft Shirt","duration":129,"year":1996,"medium":"AVI","originalVersion":false,"translated":false,"subtitled":false,"thumbnail":"https://picsum.photos/110/160?image=56","cover":"https://picsum.photos/400/600?image=56"},{"id":58,"localTitle":"Practical Cotton Soap","originalTitle":"Refined Frozen Hat","duration":136,"year":1991,"medium":"DVD","originalVersion":true,"translated":true,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=57","cover":"https://picsum.photos/400/600?image=57"},{"id":59,"localTitle":"Unbranded Rubber Pants","originalTitle":"Handmade Steel Chips","duration":101,"year":2002,"medium":"AVI","originalVersion":true,"translated":true,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=58","cover":"https://picsum.photos/400/600?image=58"},{"id":60,"localTitle":"Handcrafted Wooden Cheese","originalTitle":"Tasty Cotton Bacon","duration":146,"year":1993,"medium":"DVD","originalVersion":true,"translated":false,"subtitled":true,"thumbnail":"https://picsum.photos/110/160?image=59","cover":"https://picsum.photos/400/600?image=59"}]
        }
    }
}
</script>

<style lang="less">
.v-MovieIndex__filter {
    input[type='number'] {
        width: 6em;
    }
}

.v-MovieIndex__actions {
    span {
        cursor: pointer;
    }
}

.v-MovieIndex__card-list {
    display: flex;
    flex-wrap: wrap;
    align-items: stretch;
    justify-content: space-around;
}

.v-MovieIndex__text-list ul {
    list-style-type: none;
    text-align: left;
}
</style>