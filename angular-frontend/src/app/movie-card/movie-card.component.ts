import { Component, OnInit, Input } from '@angular/core';
import { Movie } from '../models/movie';
import hexToRgba from 'hex-to-rgba';

@Component({
  selector: 'app-movie-card',
  templateUrl: './movie-card.component.html',
  styleUrls: ['./movie-card.component.less']
})
export class MovieCardComponent implements OnInit {
  @Input() movie: Movie;

  constructor() { }

  ngOnInit() {
  }

  get coverUrl(): string {
    if (!this.movie.coverUrl) {
        return null;
    }
    //return (contextRoot === '/' ? '' : contextRoot) + this.movie.coverUrl;
    // TODO: configure the proxy
    return 'http://localhost:16073' + this.movie.coverUrl;
  }

  get coverColorOpaque(): string {
    if (!this.movie.coverDominantColor) {
      return 'rgba(128, 128, 128, 1)'
    }
    return hexToRgba(this.movie.coverDominantColor, '1');
  }

  get coverColorTransparent(): string {
    if (!this.movie.coverDominantColor) {
      return 'rgba(128, 128, 128, 0)'
    }
    return hexToRgba(this.movie.coverDominantColor, '0');
  }

  get coverAlt(): string {
    return this.movie.localTitle;
  }

}
