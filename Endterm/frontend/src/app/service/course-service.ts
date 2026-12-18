import {inject, Service} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {environment} from '../../environments/environment';
import {Observable} from 'rxjs';
import {Course, SaveCourse} from '../dto/course';

@Service()
export class CourseService {
    private backendUrl = environment.backendUrl;
    private http = inject(HttpClient);

    public getAllGroups(): Observable<Course[]> {
        return this.http.get<Course[]>(`${this.backendUrl}/courses/all`);
    }

    public addCourse(dto: SaveCourse): Observable<Course> {
        return this.http.post<Course>(
            `${this.backendUrl}/courses/add`,
            dto,
            {
                headers: {
                    'Authorization': `Bearer ${localStorage.getItem('token')}`
                }
            }
        );
    }

    public updateCourse(id: number, dto: SaveCourse): Observable<Course> {
        return this.http.put<Course>(
            `${this.backendUrl}/courses/edit/${id}`,
            dto,
            {
              headers: {
                'Authorization': `Bearer ${localStorage.getItem('token')}`
              }
            }
        );
    }
}
