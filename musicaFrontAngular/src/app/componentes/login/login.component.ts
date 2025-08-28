import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, Validators } from '@angular/forms';
import { AuthService } from '../../auth/service/auth.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.scss']
})
export class LoginComponent {
  form;
  error = '';
  token = '';
  constructor(private fb: FormBuilder, private auth: AuthService) {
    this.form = this.fb.group({
      username: ['', Validators.required],
      password: ['', Validators.required]
    });
  }
  login() {
    this.error = '';
    this.token = '';
    if (this.form.valid) {
      const username = this.form.value.username ?? '';
      const password = this.form.value.password ?? '';
      this.auth.login(username, password).subscribe({
        next: token => {
          this.token = token;
          localStorage.setItem('auth_token', token);
          console.log(token)
        },
        error: err => this.error = err.error || 'Credenciales inválidas'
      });
    }
  }

  


  login2(): void {
  this.error = '';
  this.token = '';

  if (!this.form.valid) {
    this.error = 'Por favor completa todos los campos correctamente.';
    return;
  }

  const { username, password } = this.form.value;
  const safeUsername: string = username ?? '';
  const safePassword: string = password ?? '';

  this.auth.login(safeUsername, safePassword).subscribe({
  next: (response: any) => {
    this.token = response.token;
    localStorage.setItem('auth_token', this.token);
    console.log('Token:', this.token);
  },
  error: err => {
    console.error('Error:', err);
    this.error = err.error?.message || 'Credenciales inválidas';
  }
});
}


}
