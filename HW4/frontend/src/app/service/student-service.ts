import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';
import {Student} from '../dto/student';
import {Injectable} from '@angular/core';

@Injectable()
export class StudentService {
    constructor(private http: HttpClient) {
    }

    public getAllStudents(): Observable<Student[]> {
        return this.http.get<Student[]>('http://localhost:8081/students/all');
    }
}
