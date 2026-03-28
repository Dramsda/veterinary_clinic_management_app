import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { HttpErrorResponse } from '@angular/common/http';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { WlascicielService } from './wlasciciel.service';
import { Wlasciciel } from '../models/wlasciciel.model';

@Component({
  selector: 'app-wlasciciel-edit',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './wlasciciel-edit.component.html'
})
export class WlascicielEditComponent implements OnInit {

  uuid: string = '';
  imie = '';
  nazwisko = '';

  loading = true;
  error?: string;

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private service: WlascicielService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.uuid = this.route.snapshot.paramMap.get('id')!;
    console.log('id:'+ this.uuid);

    if (!this.uuid) {
      this.error = 'Brak id w adresie.';
      this.loading = false;
      return;
    }

    this.service.getWlasciciel(this.uuid).subscribe({
      next: (w: Wlasciciel) => {
        this.imie = w.imie;
        this.nazwisko = w.nazwisko;
        this.loading = false;

        console.log('Pobrano dane:', w);
        this.cdr.detectChanges();
      },
      error: (err: HttpErrorResponse) => {
        console.error(err);
        this.error = 'Nie udało się wczytać danych właściciela.';
        this.loading = false;
        this.cdr.detectChanges();
      }
    });
  }

  save(): void {
    this.service.updateWlasciciel(this.uuid, {
      imie: this.imie,
      nazwisko: this.nazwisko
    }).subscribe({
      next: () => this.router.navigateByUrl('/wlasciciele'),
      error: (err: HttpErrorResponse) => {
        console.error(err);
        this.error = 'Nie udało się zapisać zmian.';
        this.cdr.detectChanges();
      }
    });
  }

  cancel(): void {
    this.router.navigateByUrl('/wlasciciele');
  }
}
