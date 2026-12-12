import {Component, inject, OnInit, signal} from '@angular/core';
import {Profile} from '../../dto/profile';
import {AuthService} from '../../service/auth-service';
import {toSignal} from '@angular/core/rxjs-interop';

@Component({
  selector: 'app-profile-component',
  standalone: false,
  styleUrl: './profile-component.css',
  templateUrl: './profile-component.html',
})
export class ProfileComponent {
    private authService = inject(AuthService);
    protected profile = toSignal(this.authService.getProfileData());
}
