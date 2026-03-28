import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Zwierze } from '../models/zwierze.model';

@Injectable({
  providedIn: 'root'
})
export class ZwierzeService {
  private readonly apiUrl = 'http://localhost:8081/api/wlasciciel';
  private readonly zwierzeUrl = 'http://localhost:8081/api/zwierze';

  constructor(private http: HttpClient) {}

  getZwierzetaDlaWlasciciela(wlascicielId: string): Observable<Zwierze[]> {
    return this.http.get<Zwierze[]>(`${this.apiUrl}/${wlascicielId}/zwierzeta`);
  }

  createZwierze(wlascicielId: string, dane: { imie: string; dataUrodzenia: string }): Observable<void> {
    return this.http.post<void>(`${this.apiUrl}/${wlascicielId}/zwierzeta`, dane);
  }

  deleteZwierzeWlasciciela(wlascicielId: string, zwierzeId: string): Observable<void> {
    return this.http.delete<void>(`${this.zwierzeUrl}/${zwierzeId}`);
  }

  getZwierze(zwierzeId: string): Observable<Zwierze> {
    return this.http.get<Zwierze>(`${this.zwierzeUrl}/${zwierzeId}`);
  }

  updateZwierze(zwierzeId: string, dane: { imie: string; dataUrodzenia: string }): Observable<void> {
    return this.http.put<void>(`${this.zwierzeUrl}/${zwierzeId}`, dane);
  }
}
