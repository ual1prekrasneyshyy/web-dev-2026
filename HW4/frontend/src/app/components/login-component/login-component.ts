import { Component } from '@angular/core';
import {Router} from '@angular/router';
import {AuthService} from '../../service/auth-service';

@Component({
  selector: 'app-login-component',
  standalone: false,
  styleUrl: './login-component.css',
  templateUrl: './login-component.html',
})
export class LoginComponent {
    login: string = ''
    password: string = ''

    constructor(private auth: AuthService, private router: Router) {
    }

    onLogin() {
        this.auth.login({login: this.login, password: this.password}).subscribe(_ => {
            this.router.navigate(['/profile']);
        });
    }
}
