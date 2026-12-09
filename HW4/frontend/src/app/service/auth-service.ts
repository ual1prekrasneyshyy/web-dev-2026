import {HttpClient} from '@angular/common/http';
import {Injectable} from '@angular/core';
import {map, Observable} from 'rxjs';
import {Profile} from '../dto/profile';
import {TokenContainer} from '../dto/tokenContainer';
import {Login} from '../dto/login';

@Injectable()
export class AuthService {
    constructor(private http: HttpClient) {
    }

    public login(login: Login): Observable<TokenContainer> {
        return this.http.post<TokenContainer>(`http://localhost:8081/auth/login`, login)
            .pipe(map(res => {
                localStorage.setItem('token', res['token'])
                return res;
            }));
    }

    public getProfileData(): Observable<Profile> {
        return this.http.get<Profile>('http://localhost:8081/user/profile');
    }
}

