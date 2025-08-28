import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, NavigationEnd } from '@angular/router';
import { filter } from 'rxjs';
import { ListaDeReproduccionService } from '../../listas/service/lista-de-reproduccion.service';
import { ListaDeReproduccionDto } from '../../listas/dto/lista-de-reproduccion.dto';

@Component({
  selector: 'app-lista-list',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './lista-list.component.html',
  styleUrls: ['./lista-list.component.scss']
})
export class ListaListComponent implements OnInit {
  listas: ListaDeReproduccionDto[] = [];
  constructor(private service: ListaDeReproduccionService, private router: Router) {}

  ngOnInit() {
    this.loadListas();
    this.router.events.pipe(filter(e => e instanceof NavigationEnd)).subscribe(() => {
      this.loadListas();
    });
  }

  private loadListas() {
    this.service.listarTodas().subscribe(l => this.listas = l);
  }
}
