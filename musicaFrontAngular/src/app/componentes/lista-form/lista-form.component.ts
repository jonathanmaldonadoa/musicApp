import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, Validators } from '@angular/forms';
import { ListaDeReproduccionService } from '../../listas/service/lista-de-reproduccion.service';

@Component({
  selector: 'app-lista-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './lista-form.component.html',
  styleUrls: ['./lista-form.component.scss']
})
export class ListaFormComponent {
  form;
  creada = false;
  constructor(private fb: FormBuilder, private service: ListaDeReproduccionService) {
    this.form = this.fb.group({
      nombre: ['', Validators.required],
      descripcion: ['', Validators.required]
    });
  }
  crear() {
    if (this.form.valid) {
      const dto = {
        nombre: this.form.value.nombre ?? '',
        descripcion: this.form.value.descripcion ?? ''
      };
      this.service.crear(dto).subscribe(() => this.creada = true);
    }
  }
}
