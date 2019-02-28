import { BrowserModule } from '@angular/platform-browser';
import { NgModule } from '@angular/core';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { MovieIndexComponent } from './movie-index/movie-index.component';
import { ImageIndexComponent } from './image-index/image-index.component';
import { TextIndexComponent } from './text-index/text-index.component';

@NgModule({
  declarations: [
    AppComponent,
    MovieIndexComponent,
    ImageIndexComponent,
    TextIndexComponent
  ],
  imports: [
    BrowserModule,
    AppRoutingModule
  ],
  providers: [],
  bootstrap: [AppComponent]
})
export class AppModule { }
