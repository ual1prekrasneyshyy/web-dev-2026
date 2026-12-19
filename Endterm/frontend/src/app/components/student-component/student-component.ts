import {Component, computed, inject, OnInit, signal, WritableSignal} from '@angular/core';
import {StudentService} from '../../service/student-service';
import {rxResource, toSignal} from '@angular/core/rxjs-interop';
import {Student} from '../../dto/student';
import {GroupService} from '../../service/group-service';
import {form} from '@angular/forms/signals';


@Component({
  selector: 'app-student-component',
  standalone: false,
  styleUrl: './student-component.css',
  templateUrl: './student-component.html',
})
export class StudentComponent {
    private studentService = inject(StudentService);
    private groupService = inject(GroupService);
    protected currentPage = signal(0);
    protected studentsResource = rxResource({
        stream: () => this.studentService.getAllStudents(this.currentPage(), this.filtrationModel()),
    });

    protected groupsResource = rxResource({
      stream: () => this.groupService.getAllGroups(),
    });

    public move(page: number) {
      this.currentPage.set(page);
      this.studentsResource.reload();
    }

    protected pageNumbers = computed(() =>
        Array.from({ length: this.studentsResource.value()?.pages ?? 0 }, (_, i) => i)
    );

    protected filtrationModel = signal({
      name: '',
      group_id: '',
      min_gpa: '',
      max_gpa: '',
      sort_param_1: '',
      sort_param_2: '',
      sort_param_3: '',
      sort_order_1: '',
      sort_order_2: '',
      sort_order_3: '',
    });

    protected filtrationForm = form(this.filtrationModel);

    protected reload() {
        console.log(this.filtrationModel());
        this.studentsResource.reload();
    }
}
