import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { WlascicielListComponent } from './wlasciciel/wlasciciel-list.component';
import { WlascicielAddComponent } from './wlasciciel/wlasciciel-add.component';
import { WlascicielEditComponent } from './wlasciciel/wlasciciel-edit.component';
import { WlascicielDetailsComponent } from './wlasciciel/wlasciciel-details.component';
import { ZwierzeEditComponent } from './wlasciciel/zwierze-edit.component';
import { ZwierzeAddComponent } from './wlasciciel/zwierze-add.component';
import {ZwierzeDetailsComponent} from './wlasciciel/zwierze-details.component';

const routes: Routes = [
  { path: 'wlasciciele', component: WlascicielListComponent },
  { path: 'wlasciciele/new', component: WlascicielAddComponent },
  { path: 'wlasciciele/:id/edit', component: WlascicielEditComponent },
  { path: 'wlasciciele/:id/wlasciciel-details', component: WlascicielDetailsComponent },
  { path: 'wlasciciele/:id/zwierzeta/:zwierzeId/edit', component: ZwierzeEditComponent },
  { path: 'wlasciciele/:id/zwierzeta/new', component: ZwierzeAddComponent },
  {path: 'wlasciciele/:id/zwierzeta/:zwierzeId', component: ZwierzeDetailsComponent },
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
