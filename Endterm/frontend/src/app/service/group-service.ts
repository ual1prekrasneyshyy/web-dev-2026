import {inject, Service} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';
import {environment} from '../../environments/environment';
import {Group, SaveGroup} from '../dto/group';

@Service()
export class GroupService {
    private backendUrl = environment.backendUrl;
    private http = inject(HttpClient);

    public getAllGroups(): Observable<Group[]> {
        return this.http.get<Group[]>(`${this.backendUrl}/groups/all`);
    }

    public addGroup(dto: SaveGroup): Observable<Group> {
        return this.http.post<Group>(
            `${this.backendUrl}/groups/add`,
            dto,
            {
                headers: {
                    'Authorization': `Bearer ${localStorage.getItem('token')}`
                }
            }
        );
    }

    public updateGroup(id: number, dto: SaveGroup): Observable<Group> {
        return this.http.put<Group>(
            `${this.backendUrl}/groups/edit/${id}`,
            dto,
            {
                headers: {
                    'Authorization': `Bearer ${localStorage.getItem('token')}`
                }
            }
        );
    }
}
