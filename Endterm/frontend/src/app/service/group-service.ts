import {inject, Service} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';
import {environment} from '../../environments/environment';
import {Group} from '../dto/group';

@Service()
export class GroupService {
    private backendUrl = environment.backendUrl;
    private http = inject(HttpClient);

    public getAllGroups(): Observable<Group[]> {
        return this.http.get<Group[]>(`${this.backendUrl}/groups/all`);
    }
}
