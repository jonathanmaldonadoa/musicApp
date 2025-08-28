
import { CancionFormComponent } from './canciones/components/cancion-form/cancion-form.component';
import { Routes } from '@angular/router';
import { ListaListComponent } from './componentes/lista-list/lista-list.component';
import { ListaFormComponent } from './componentes/lista-form/lista-form.component';
import { ListaDetalleComponent } from './componentes/lista-detalle/lista-detalle.component';
import { ListaBuscarNombreComponent } from './componentes/lista-buscar-nombre/lista-buscar-nombre.component';
import { ListaCancionesComponent } from './componentes/lista-canciones/lista-canciones.component';
import { ListaEliminarComponent } from './componentes/lista-eliminar/lista-eliminar.component';
import { LoginComponent } from './componentes/login/login.component';
import { CancionListComponent } from './canciones/components/cancion-list/cancion-list.component';

export const routes: Routes = [
  { path: '', redirectTo: 'canciones', pathMatch: 'full' }, // redirección por defecto
  { path: 'canciones', component: CancionListComponent },
  { path: 'canciones/nueva', component: CancionFormComponent },

  // Rutas para listas de reproducción
  { path: 'listas', component: ListaListComponent },
  { path: 'listas/nueva', component: ListaFormComponent },
  { path: 'listas/detalle/:id', component: ListaDetalleComponent },
  { path: 'listas/buscar-nombre', component: ListaBuscarNombreComponent },
  { path: 'listas/canciones', component: ListaCancionesComponent },
  { path: 'listas/eliminar', component: ListaEliminarComponent },

  { path: 'login', component: LoginComponent },

  // Ruta para manejar errores o rutas no encontradas
  { path: '**', redirectTo: 'canciones' }
];

