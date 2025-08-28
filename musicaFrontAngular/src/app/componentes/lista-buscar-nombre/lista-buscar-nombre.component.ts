import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, NavigationEnd } from '@angular/router';
import { filter } from 'rxjs';
import { ListaDeReproduccionService } from '../../listas/service/lista-de-reproduccion.service';
import { ListaDeReproduccionDto } from '../../listas/dto/lista-de-reproduccion.dto';

@Component({
  selector: 'app-lista-buscar-nombre',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './lista-buscar-nombre.component.html',
  styleUrls: ['./lista-buscar-nombre.component.scss']
})
export class ListaBuscarNombreComponent implements OnInit {
  nombre = '';
  listas: ListaDeReproduccionDto[] = [];
  constructor(private service: ListaDeReproduccionService, private router: Router) {}

  ngOnInit() {
    // Si hay un nombre, buscar automáticamente al cargar el componente
    if (this.nombre.trim()) {
      this.buscar();
    }
    this.router.events.pipe(filter(e => e instanceof NavigationEnd)).subscribe(() => {
      if (this.nombre.trim()) {
        this.buscar();
      }
    });
  }

  buscar() {
    if (this.nombre.trim()) {
      this.service.buscarPorNombre(this.nombre).subscribe(l => this.listas = l);
    } else {
      this.listas = [];
    }
  }
}
