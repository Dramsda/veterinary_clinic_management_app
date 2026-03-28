import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { ZwierzeService } from './zwierze.service';
import { Zwierze } from '../models/zwierze.model';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-zwierze-details',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './zwierze-details.component.html'
})
export class ZwierzeDetailsComponent implements OnInit {
  wlascicielId = '';
  zwierzeId = '';
  zwierze?: Zwierze;
  error = '';

  constructor(
    private route: ActivatedRoute,
    private service: ZwierzeService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.wlascicielId = this.route.snapshot.paramMap.get('id')!;
    this.zwierzeId = this.route.snapshot.paramMap.get('zwierzeId')!;

    console.log('ID Właściciela:', this.wlascicielId);
    console.log('ID Zwierzęcia:', this.zwierzeId);

    if (this.zwierzeId) {
      this.service.getZwierze(this.zwierzeId).subscribe({
        next: (data) => {
          console.log('Pobrane dane:', data);
          this.zwierze = data;

          this.cdr.detectChanges();
        },
        error: (err) => {
          console.error(err);
          this.error = 'Nie udało się pobrać szczegółów zwierzęcia.';
          this.cdr.detectChanges();
        }
      });
    } else {
      this.error = "Błąd: Brak ID zwierzęcia w adresie URL.";
      this.cdr.detectChanges();
    }
  }
}
