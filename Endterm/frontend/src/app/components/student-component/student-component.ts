import {Component, inject, OnInit, signal} from '@angular/core';
import {StudentService} from '../../service/student-service';
import {toSignal} from '@angular/core/rxjs-interop';


@Component({
  selector: 'app-student-component',
  standalone: false,
  styleUrl: './student-component.css',
  templateUrl: './student-component.html',
})
export class StudentComponent {
    private studentService = inject(StudentService);
    protected students = toSignal(this.studentService.getAllStudents());

}
