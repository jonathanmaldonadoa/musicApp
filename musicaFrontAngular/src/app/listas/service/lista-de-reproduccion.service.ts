import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ListaDeReproduccionDto } from '../dto/lista-de-reproduccion.dto';
import { ListaDeReproduccionCancionDto } from '../dto/lista-de-reproduccion-cancion.dto';

@Injectable({ providedIn: 'root' })
export class ListaDeReproduccionService {
  private apiUrl = 'http://localhost:8080/lists';

  constructor(private http: HttpClient) {}

  listarTodas(): Observable<ListaDeReproduccionDto[]> {
    return this.http.get<ListaDeReproduccionDto[]>(this.apiUrl);
  }

  crear(dto: ListaDeReproduccionDto): Observable<ListaDeReproduccionDto> {
    return this.http.post<ListaDeReproduccionDto>(this.apiUrl, dto);
  }

  obtenerPorId(id: number): Observable<ListaDeReproduccionDto> {
    return this.http.get<ListaDeReproduccionDto>(`${this.apiUrl}/buscarid/${id}`);
  }

  buscarPorNombre(nombre: string): Observable<ListaDeReproduccionDto[]> {
    return this.http.get<ListaDeReproduccionDto[]>(`${this.apiUrl}/buscarnombre/${nombre}`);
  }

  obtenerCancionesPorNombreLista(nombre: string): Observable<ListaDeReproduccionCancionDto> {
    return this.http.get<ListaDeReproduccionCancionDto>(`${this.apiUrl}/${nombre}`);
  }

  eliminarPorId(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}
