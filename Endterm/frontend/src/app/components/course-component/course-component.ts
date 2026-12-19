import {Component, inject, signal} from '@angular/core';
import {CourseService} from '../../service/course-service';
import {rxResource, toSignal} from '@angular/core/rxjs-interop';
import {form} from '@angular/forms/signals';
import {Router} from '@angular/router';

@Component({
  selector: 'app-course-component',
  standalone: false,
  styleUrl: './course-component.css',
  templateUrl: './course-component.html',
})
export class CourseComponent {
    private courseService = inject(CourseService);
    protected isAdding = signal(false);
    protected isUpdating = signal(false);
    protected coursesResource = rxResource({
        stream: () => this.courseService.getAllGroups(),
    });

    private addCourseModel = signal({
        courseCode: '',
        courseName: '',
        description: '',
        credits: 0,
    });

    protected updateCourseModel = signal({
        courseId: 0,
        courseCode: '',
        courseName: '',
        description: '',
        credits: 0,
    });

    protected addForm = form(this.addCourseModel);
    protected updateForm = form(this.updateCourseModel);

    protected onAdd() {
        this.courseService.addCourse(this.addCourseModel()).subscribe(newCourse => {
            this.isAdding.set(false);
            this.coursesResource.reload();
        }, err => {
            alert("Error");
            this.isAdding.set(false);
        });
    }

    protected onChooseToEdit(id: number) {
        const chosenCourse = this.coursesResource.value()?.find(c => c.courseId === id);
        if(chosenCourse) {
            this.isUpdating.set(true);
            this.updateCourseModel.set(chosenCourse);
        }
    }

    protected onUpdate(id: number) {
        this.courseService.updateCourse(id, this.updateCourseModel()).subscribe(c => {
            this.isUpdating.set(false);
            this.coursesResource.reload();
        }, err => {
            alert("Error");
            this.isUpdating.set(false);
        });
    }
}
