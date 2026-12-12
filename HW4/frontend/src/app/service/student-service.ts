import {HttpClient} from '@angular/common/http';
import {Student} from '../dto/student';
import {inject, Service} from '@angular/core';
import {Observable} from 'rxjs';
import {environment} from '../../environments/environment';

@Service()
export class StudentService {
    private backendUrl = environment.backendUrl;
    private http = inject(HttpClient);

    public getAllStudents(): Observable<Student[]> {
      return this.http.get<Student[]>(`${this.backendUrl}/students/all`);
    }
}
