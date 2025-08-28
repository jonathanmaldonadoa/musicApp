import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, Validators } from '@angular/forms';
import { HttpClientModule } from '@angular/common/http';
import { CancionService } from '../../service/cancion.service';
import { CancionDto } from '../../dto/cancion.dto';

@Component({
  selector: 'app-cancion-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, HttpClientModule],
  templateUrl: './cancion-form.component.html',
  styleUrls: ['./cancion-form.component.scss']
})
export class CancionFormComponent {
  form;
  loading = false;
  success = false;
  error = '';

  constructor(
    private fb: FormBuilder,
    private cancionService: CancionService,
    private router: Router
  ) {
    this.form = this.fb.group({
      titulo: ['', Validators.required],
      artista: ['', Validators.required],
      album: ['', Validators.required],
      anno: ['', Validators.required],
      genero: ['', Validators.required]
    });
  }

  submit() {
    this.success = false;
    this.error = '';
    if (this.form.invalid) return;
    this.loading = true;
    const cancion: CancionDto = this.form.value as CancionDto;
    this.cancionService.crear(cancion).subscribe({
      next: () => {
        this.success = true;
        this.form.reset();
        this.loading = false;
        this.router.navigate(['/canciones']);
      },
      error: (err) => {
        this.error = 'Error al crear la canción';
        this.loading = false;
      }
    });
  }
}
