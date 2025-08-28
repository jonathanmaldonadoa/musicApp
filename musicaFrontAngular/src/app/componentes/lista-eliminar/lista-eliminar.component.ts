import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ListaDeReproduccionService } from '../../listas/service/lista-de-reproduccion.service';

@Component({
  selector: 'app-lista-eliminar',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './lista-eliminar.component.html',
  styleUrls: ['./lista-eliminar.component.scss']
})
export class ListaEliminarComponent {
  id?: number;
  eliminado = false;
  constructor(private service: ListaDeReproduccionService) {}
  eliminar() {
    if (this.id) {
      this.service.eliminarPorId(this.id).subscribe(() => this.eliminado = true);
    }
  }
}
