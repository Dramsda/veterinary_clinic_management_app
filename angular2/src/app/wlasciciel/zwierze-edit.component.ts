import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { ZwierzeService } from './zwierze.service';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { HttpErrorResponse } from '@angular/common/http';

@Component({
  selector: 'app-zwierze-edit',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './zwierze-edit.component.html'
})
export class ZwierzeEditComponent implements OnInit {
  wlascicielId = '';
  zwierzeId = '';

  imie = '';
  dataUrodzenia = '';

  error = '';

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private service: ZwierzeService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.wlascicielId = this.route.snapshot.paramMap.get('id')!;
    this.zwierzeId = this.route.snapshot.paramMap.get('zwierzeId')!;

    if (this.zwierzeId) {
      this.service.getZwierze(this.zwierzeId).subscribe({
        next: (zwierze) => {
          this.imie = zwierze.imie;
          this.dataUrodzenia = zwierze.dataUrodzenia;

          this.cdr.detectChanges();
        },
        error: (err) => {
          console.error(err);
          this.error = 'Nie udało się pobrać danych zwierzęcia.';
        }
      });
    }
  }

  save(): void {
    this.service.updateZwierze(this.zwierzeId, {
      imie: this.imie,
      dataUrodzenia: this.dataUrodzenia
    }).subscribe({
      next: () => {
        this.router.navigate(['/wlasciciele', this.wlascicielId, 'wlasciciel-details']);
      },
      error: (err: HttpErrorResponse) => {
        console.error(err);
        this.error = 'Błąd podczas zapisu zmian.';
      }
    });
  }

  cancel(): void {
    this.router.navigate(['/wlasciciele', this.wlascicielId, 'wlasciciel-details']);
  }
}
