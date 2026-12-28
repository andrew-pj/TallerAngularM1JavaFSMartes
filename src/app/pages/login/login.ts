import { HttpErrorResponse } from '@angular/common/http';
import { Component, inject, signal } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { AuthService } from '../../services/auth-service';
import { mensajeDeError } from '../../shared/mensaje-error';

@Component({
  selector: 'app-login',
  styleUrl: './login.css',
  templateUrl: './login.html',
})
export class Login {
  private readonly auth = inject(AuthService);
  private readonly router = inject(Router);
  private readonly route = inject(ActivatedRoute);

  readonly correo = signal('');
  readonly contrasena = signal('');
  readonly error = signal('');
  readonly enviando = signal(false);

  ingresar(): void {
    if (this.enviando()) {
      return;
    }
    this.error.set('');
    this.enviando.set(true);
    this.auth.ingresar(this.correo(), this.contrasena()).subscribe({
      next: () => {
        this.enviando.set(false);
        const returnUrl = this.route.snapshot.queryParamMap.get('returnUrl');
        void this.router.navigateByUrl(returnUrl || '/mascotas');
      },
      error: (error: HttpErrorResponse) => {
        this.enviando.set(false);
        const mensaje = error.error?.mensaje;
        this.error.set(
          typeof mensaje === 'string' && mensaje.trim().length > 0
            ? mensaje
            : mensajeDeError(error),
        );
      },
    });
  }
}
