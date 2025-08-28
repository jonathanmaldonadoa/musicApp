import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { CancionDto } from '../dto/cancion.dto';

@Injectable({ providedIn: 'root' })
export class CancionService {
  private apiUrl = 'http://localhost:8080/api/canciones';

  constructor(private http: HttpClient) {}

  listar(): Observable<CancionDto[]> {
    return this.http.get<CancionDto[]>(this.apiUrl);
  }

  crear(cancion: CancionDto): Observable<CancionDto> {
    return this.http.post<CancionDto>(this.apiUrl, cancion);
  }

  obtenerPorId(id: number): Observable<CancionDto> {
    return this.http.get<CancionDto>(`${this.apiUrl}/${id}`);
  }

  eliminar(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}
