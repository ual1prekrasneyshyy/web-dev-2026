import { CanActivateFn } from '@angular/router';
import {inject} from '@angular/core';
import {AuthService} from '../service/auth-service';

export const anonymousGuardGuard: CanActivateFn = (route, state) => {
    const authService = inject(AuthService);
    return authService.currentUser() == undefined || authService.currentUser() == null;
};
