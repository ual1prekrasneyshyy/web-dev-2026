import {HttpClient} from '@angular/common/http';
import {ResponseContainer} from '../dto/student';
import {inject, Service} from '@angular/core';
import {Observable, tap} from 'rxjs';
import {environment} from '../../environments/environment';

@Service()
export class StudentService {
    private backendUrl = environment.backendUrl;
    private http = inject(HttpClient);

    public getAllStudents(currentPage: number, filters: any): Observable<ResponseContainer> {
        return this.http.get<ResponseContainer>(`${this.backendUrl}/students/all?page=${currentPage}`, {params: filters});
    }
}
