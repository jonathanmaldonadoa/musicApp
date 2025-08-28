import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClientModule } from '@angular/common/http';
import { CancionService } from '../../service/cancion.service';
import { CancionDto } from '../../dto/cancion.dto';

@Component({
  selector: 'app-cancion-list',
  standalone: true,
  imports: [CommonModule, HttpClientModule],
  templateUrl: './cancion-list.component.html',
  styleUrls: ['./cancion-list.component.scss']
})
export class CancionListComponent implements OnInit {
  canciones: CancionDto[] = [];
  loading = false;

  constructor(private cancionService: CancionService) {}

  ngOnInit(): void {
    this.cargarCanciones();
  }

  cargarCanciones(): void {
    this.loading = true;
    this.cancionService.listar().subscribe({
      next: (data) => {
        this.canciones = data;
        this.loading = false;
      },
      error: () => {
        this.loading = false;
      }
    });
  }
}
