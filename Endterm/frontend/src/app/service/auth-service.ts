import {HttpClient} from '@angular/common/http';
import {inject, Service, signal} from '@angular/core';
import {map, Observable} from 'rxjs';
import {Profile} from '../dto/profile';
import {CurrentUser, LoginResponse} from '../dto/loginResponse';
import {Login} from '../dto/login';
import {Registration} from '../dto/registration';
import {environment} from '../../environments/environment';

@Service()
export class AuthService {
    private backendUrl = environment.backendUrl;
    private http = inject(HttpClient);
    public currentUser = signal<CurrentUser | undefined | null>(undefined);

    public login(login: Login): Observable<LoginResponse> {
        return this.http.post<LoginResponse>(`${this.backendUrl}/auth/login`, login)
            .pipe(map(res => {
                localStorage.setItem('token', res['token']);
                this.currentUser.set({fullName: res['fullName']});
                return res;
            }));
    }

    public getProfileData(): Observable<Profile> {
        return this.http.get<Profile>(`${this.backendUrl}/users/profile`, {
            headers: {
                'Authorization': `Bearer ${localStorage.getItem('token')}`
            }
        });
    }

    public register(registration: Registration): Observable<String> {
        return this.http.post<String>(`${this.backendUrl}/users/register`, registration);
    }

    public logout() {
        localStorage.removeItem('token');
        this.currentUser.set(undefined);
    }
}

