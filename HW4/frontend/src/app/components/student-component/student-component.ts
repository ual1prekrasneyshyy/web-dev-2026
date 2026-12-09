import {Component, OnInit} from '@angular/core';
import {Student} from '../../dto/student';
import {StudentService} from '../../service/student-service';

@Component({
  selector: 'app-student-component',
  standalone: false,
  styleUrl: './student-component.css',
  templateUrl: './student-component.html',
})
export class StudentComponent implements OnInit {
    students: Student[] = [];

    constructor (private studentService: StudentService) { }

    ngOnInit() {
        this.studentService.getAllStudents().subscribe(students => {
          console.log("Loaded ...");
            this.students = students;
        });
    }
}
