import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import {forkJoin, map, Observable, switchMap} from 'rxjs';
import { Wlasciciel } from '../models/wlasciciel.model';
import { WlascicielListDto } from '../models/WlascicielListDto.model';

@Injectable({
  providedIn: 'root'
})
export class WlascicielService {
  private readonly apiUrl = 'http://localhost:8080/api/wlasciciel';

  constructor(private http: HttpClient) { }

  getWlasciciele(): Observable<Wlasciciel[]> {
    return this.http.get<WlascicielListDto[]>(this.apiUrl).pipe(
      switchMap(dtos =>
        forkJoin(
          dtos.map(dto =>
            this.getWlasciciel(dto.uuid).pipe(
              map(w => ({
                ...w,
                uuid: dto.uuid
              }))
            )
          )
        )
      )
    );
  }


  deleteWlasciciel(uuid: string): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${uuid}`);
  }
  createWlasciciel(body: { imie: string; nazwisko: string }): Observable<void> {
    return this.http.post<void>(this.apiUrl, body);
  }
  getWlasciciel(id: string) {
    return this.http.get<Wlasciciel>(`${this.apiUrl}/${id}`);
  }

  updateWlasciciel(id: string, body: { imie: string, nazwisko: string }) {
    return this.http.put<void>(`${this.apiUrl}/${id}`, body);
  }


}
