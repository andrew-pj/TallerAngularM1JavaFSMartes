import { HttpErrorResponse, HttpInterceptorFn } from '@angular/common/http';
import { Injector, inject } from '@angular/core';
import { Router } from '@angular/router';
import { catchError, throwError } from 'rxjs';
import { AuthService } from '../services/auth-service';

export const erroresInterceptor: HttpInterceptorFn = (req, next) => {
  // No pedimos AuthService aquí: su constructor hace una petición HTTP y se armaría un ciclo (NG0200).
  const injector = inject(Injector);
  const router = inject(Router);

  return next(req).pipe(
    catchError((error: HttpErrorResponse) => {
      if (error.status === 401 && !router.url.startsWith('/login')) {
        const returnUrl = router.url;
        injector.get(AuthService).salir();
        void router.navigate(['/login'], { queryParams: { returnUrl } });
      }
      return throwError(() => error);
    }),
  );
};
