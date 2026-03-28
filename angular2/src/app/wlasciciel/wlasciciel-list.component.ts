import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { WlascicielService } from './wlasciciel.service';
import { Wlasciciel } from '../models/wlasciciel.model';
import { Router } from '@angular/router';

@Component({
  selector: 'app-wlasciciel-list',
  templateUrl: './wlasciciel-list.component.html',
  styles: [`
    table { width: 100%; border-collapse: collapse; margin-top: 20px; }
    th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
    th { background-color: #f2f2f2; }
    .button1 { cursor: pointer; background-color: #ff4444; color: white; margin: 10px; padding: 5px 10px; }
    .button2 { cursor: pointer; background-color: #004444; color: white; margin: 10px; padding: 5px 10px; }
    .button3 { cursor: pointer; background-color: blue; color: white; margin: 10px; padding: 5px 10px; }
  `],
  standalone: false
})
export class WlascicielListComponent implements OnInit {
  wlasciciele: Wlasciciel[] = [];

  constructor(
    private service: WlascicielService,
    private cdr: ChangeDetectorRef,
    private router: Router
) { }

  ngOnInit(): void {
    this.service.getWlasciciele().subscribe(data => {
      this.wlasciciele = data;
      console.log("Dane pobrane:", data);

      this.cdr.detectChanges();
    });
  }
  onEdit(w: Wlasciciel): void {
    this.router.navigate(['/wlasciciele', w.uuid, 'edit']);
  }
  onDelete(wlasciciel : Wlasciciel): void {
    if (confirm(`Czy na pewno usunąć: ${wlasciciel.imie} ${wlasciciel.nazwisko}?`)) {
      this.service.deleteWlasciciel(wlasciciel.uuid).subscribe(() => {
        this.wlasciciele = this.wlasciciele.filter(w => w.uuid !== wlasciciel.uuid);

        this.cdr.detectChanges();
      });
    }
  }

  onDetails(w: Wlasciciel): void {
    this.router.navigate(['/wlasciciele', w.uuid, 'wlasciciel-details']);
  }

}
