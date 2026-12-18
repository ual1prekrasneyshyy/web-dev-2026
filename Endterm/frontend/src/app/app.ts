import {Component, inject, signal} from '@angular/core';
import {AuthService} from './service/auth-service';
import {Router} from '@angular/router';

@Component({
  selector: 'app-root',
  standalone: false,
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App {
    private authService = inject(AuthService);
    private router = inject(Router);
    protected currentUser = this.authService.currentUser;

    protected logout() {
        this.authService.logout();
        this.router.navigate(['/login']);
    }
}
