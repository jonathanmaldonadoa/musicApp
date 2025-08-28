import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute } from '@angular/router';
import { ListaDeReproduccionService } from '../../listas/service/lista-de-reproduccion.service';
import { ListaDeReproduccionDto } from '../../listas/dto/lista-de-reproduccion.dto';

@Component({
  selector: 'app-lista-detalle',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './lista-detalle.component.html',
  styleUrls: ['./lista-detalle.component.scss']
})
export class ListaDetalleComponent {
  lista?: ListaDeReproduccionDto;
  constructor(private route: ActivatedRoute, private service: ListaDeReproduccionService) {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    this.service.obtenerPorId(id).subscribe(l => this.lista = l);
  }
}
