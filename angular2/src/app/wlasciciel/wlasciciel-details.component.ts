import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { Zwierze } from '../models/zwierze.model';
import { ZwierzeService } from './zwierze.service';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-wlasciciel-details',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './wlasciciel-details.component.html'
})
export class WlascicielDetailsComponent implements OnInit {
  zwierzaki: Zwierze[] = [];
  wlascicielId!: string;
  error: string | null = null;

  constructor(
    private route: ActivatedRoute,
    private zwierzeService: ZwierzeService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    const id = this.route.snapshot.paramMap.get('id');
    if (!id) {
      this.error = 'Brak id właściciela w URL';
      return;
    }
    this.wlascicielId = id;

    this.loadZwierzaki();
  }

  loadZwierzaki(): void {
    this.zwierzeService.getZwierzetaDlaWlasciciela(this.wlascicielId).subscribe({
      next: (z) => {
        console.log('Pobrane zwierzęta:', z);
        this.zwierzaki = z ?? [];

        this.cdr.detectChanges();
      },
      error: (e) => {
        console.error(e);
        this.error = 'Nie udało się pobrać zwierząt';
        this.cdr.detectChanges();
      }
    });
  }
}
