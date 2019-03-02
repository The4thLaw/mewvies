import { Component, OnInit, Input } from '@angular/core';
import { MovieService } from '../services/movie.service';
import { Movie } from '../models/movie';

@Component({
  selector: 'app-movie-index',
  templateUrl: './movie-index.component.html',
  styleUrls: ['./movie-index.component.less']
})
export class MovieIndexComponent implements OnInit {
  @Input() type = 'image';

  movieList: Movie[];

  constructor(private movieService: MovieService) { }

  ngOnInit() {
    this.movieService.loadMoviesIfUnset();
    this.movieService.movieList.subscribe(movieList => {
      this.movieList = movieList;
    })
  }

}
