import {Component, OnInit} from '@angular/core';
import {Profile} from '../../dto/profile';
import {AuthService} from '../../service/auth-service';

@Component({
  selector: 'app-profile-component',
  standalone: false,
  styleUrl: './profile-component.css',
  templateUrl: './profile-component.html',
})
export class ProfileComponent implements OnInit {
    profile: Profile = {
        login: '',
        fullName: '',
        birthDate: new Date(),
        isAdmin: false
    };

    constructor(private auth: AuthService) {
    }

    ngOnInit(): void {
        this.auth.getProfileData().subscribe(data => {
            this.profile = data;
        })
    }

}
