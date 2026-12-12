import {Component, inject, signal} from '@angular/core';
import {AuthService} from '../../service/auth-service';
import {Router} from '@angular/router';
import {form} from '@angular/forms/signals';

@Component({
  selector: 'app-register-component',
  standalone: false,
  styleUrl: './register-component.css',
  templateUrl: './register-component.html',
})
export class RegisterComponent {
    private auth = inject(AuthService);
    private router = inject(Router);

    private registerModel = signal({
        login: '',
        password: '',
        confirmPassword: '',
        fullName: '',
        birthDate: new Date(),
    });

    protected registerForm = form(this.registerModel);

    onConfirm() {
        this.auth.register(this.registerModel()).subscribe(_ => {
            this.router.navigate(['/login']);
        });
    }
}
