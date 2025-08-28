
import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, NavigationEnd } from '@angular/router';
import { filter } from 'rxjs';
import { ListaDeReproduccionService } from '../../listas/service/lista-de-reproduccion.service';
import { ListaDeReproduccionCancionDto } from '../../listas/dto/lista-de-reproduccion-cancion.dto';

@Component({
  selector: 'app-lista-canciones',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './lista-canciones.component.html',
  styleUrls: ['./lista-canciones.component.scss']
})
export class ListaCancionesComponent implements OnInit {
  nombre = '';
  lista?: ListaDeReproduccionCancionDto;
  buscando = false;
  error = '';

  constructor(private service: ListaDeReproduccionService, private router: Router) {}

  ngOnInit() {
    this.router.events.pipe(filter(e => e instanceof NavigationEnd)).subscribe(() => {
      if (this.nombre.trim()) {
        this.buscar();
      }
    });
  }

  buscar() {
    this.error = '';
    if (this.nombre.trim()) {
      this.buscando = true;
      this.service.obtenerCancionesPorNombreLista(this.nombre).subscribe({
        next: l => {
          this.lista = l;
          this.buscando = false;
        },
        error: () => {
          this.error = 'No se encontraron canciones para esta lista.';
          this.lista = undefined;
          this.buscando = false;
        }
      });
    }
  }
}
