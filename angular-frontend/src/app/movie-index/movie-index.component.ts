import { Component, OnInit, Input } from '@angular/core';

@Component({
  selector: 'app-movie-index',
  templateUrl: './movie-index.component.html',
  styleUrls: ['./movie-index.component.less']
})
export class MovieIndexComponent implements OnInit {
  @Input() type = 'image';

  constructor() { }

  ngOnInit() {
  }

}
