import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Movie } from '../models/movie';
import { environment } from 'src/environments/environment';
import { Subject, BehaviorSubject } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class MovieService {
  private loaded: boolean = false;
  movieList: Subject<Movie[]>;

  constructor(private httpClient: HttpClient) {
    this.movieList = new BehaviorSubject<Movie[]>([]);
  }

  loadMovies() {
    console.log('Loading movies from ' + environment.apiRoot + 'movies');
    this.httpClient.get<Movie[]>(environment.apiRoot + 'movies').toPromise().then(movies => {
      // console.log('Loaded movies', movies);
      this.loaded = true;
      this.movieList.next(movies);
    })
  }

  loadMoviesIfUnset() {
    if (this.loaded) {
      return;
    }
    this.loadMovies();
  }
}
