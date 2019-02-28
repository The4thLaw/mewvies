import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { ImageIndexComponent } from './image-index/image-index.component';
import { TextIndexComponent } from './text-index/text-index.component';

const routes: Routes = [
  {
    path: 'images',
    component: ImageIndexComponent
  },
  {
    path: '',
    redirectTo: '/images',
    pathMatch: 'full'
  },
  {
    path: 'text',
    component: TextIndexComponent
  },
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
