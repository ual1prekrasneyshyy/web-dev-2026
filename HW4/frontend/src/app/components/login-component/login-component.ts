import {Component, inject, input, signal} from '@angular/core';
import {Router} from '@angular/router';
import {AuthService} from '../../service/auth-service';
import {form} from '@angular/forms/signals';

@Component({
  selector: 'app-login-component',
  standalone: false,
  styleUrl: './login-component.css',
  templateUrl: './login-component.html',
})
export class LoginComponent {
    private auth = inject(AuthService);
    private router = inject(Router);

    private loginModel = signal({
        login: '',
        password: '',
    });

    protected loginForm = form(this.loginModel);


    onLogin() {
        this.auth.login(this.loginModel()).subscribe(_ => {
            this.router.navigate(['/profile']);
        });
    }
}
