
import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { MenuSuperiorComponent } from './componentes/menu-superior/menu-superior.component';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, MenuSuperiorComponent],
  templateUrl: './app.html',
  styleUrl: './app.scss'
})
export class App {
  protected readonly title = signal('musicaFrontAngular');
}
