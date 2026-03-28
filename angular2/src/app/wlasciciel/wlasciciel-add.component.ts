import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { WlascicielService } from './wlasciciel.service';
import {FormsModule} from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-wlasciciel-add',
  imports: [
    CommonModule,
    FormsModule
  ],
  templateUrl: './wlasciciel-add.component.html'
})
export class WlascicielAddComponent {
  imie = '';
  nazwisko = '';
  error?: string;

  constructor(private service: WlascicielService, private router: Router) {}

  save(): void {
    this.error = undefined;

    this.service.createWlasciciel({ imie: this.imie, nazwisko: this.nazwisko }).subscribe({
      next: () => this.router.navigateByUrl('/wlasciciele'),
      error: (err) => {
        console.error(err);
        this.error = 'Nie udało się dodać właściciela.';
      }
    });
  }

  cancel(): void {
    this.router.navigateByUrl('/wlasciciele');
  }
}
