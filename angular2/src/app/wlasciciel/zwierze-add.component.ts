import { Component } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { ZwierzeService } from './zwierze.service';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-zwierze-add',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './zwierze-add.component.html'
})
export class ZwierzeAddComponent {
  wlascicielId = '';
  imie = '';
  dataUrodzenia = '';
  error = '';

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private service: ZwierzeService
  ) {
    this.wlascicielId = this.route.snapshot.paramMap.get('id')!;
  }

  save(): void {
    this.service.createZwierze(this.wlascicielId, {
      imie: this.imie,
      dataUrodzenia: this.dataUrodzenia
    }).subscribe({
      next: () => {
        this.router.navigate(['/wlasciciele', this.wlascicielId, 'wlasciciel-details']);
      },
      error: (err) => {
        console.error(err);
        this.error = 'Błąd zapisu.';
      }
    });
  }

  cancel(): void {

    this.router.navigate(['/wlasciciele', this.wlascicielId, 'wlasciciel-details']);
  }
}
