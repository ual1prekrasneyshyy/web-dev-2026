import {Component, inject, signal} from '@angular/core';
import {rxResource} from '@angular/core/rxjs-interop';
import {form} from '@angular/forms/signals';
import {GroupService} from '../../service/group-service';

@Component({
  selector: 'app-group-component',
  standalone: false,
  styleUrl: './group-component.css',
  templateUrl: './group-component.html',
})
export class GroupComponent {
    private groupService = inject(GroupService);
    protected isAdding = signal(false);
    protected isUpdating = signal(false);

    protected groupsResource = rxResource({
        stream: () => this.groupService.getAllGroups(),
    });

    private addGroupModel = signal({
        groupName: '',
    });

    protected updateGroupModel = signal({
        groupId: 0,
        groupName: '',
    });

    protected addForm = form(this.addGroupModel);
    protected updateForm = form(this.updateGroupModel);

    protected onAdd() {
        this.groupService.addGroup(this.addGroupModel()).subscribe(g => {
            this.isAdding.set(false);
            this.groupsResource.reload();
        }, err => {
            alert("Error");
            this.isAdding.set(false);
        });
    }

    protected onChooseToEdit(id: number) {
        const chosenGroup = this.groupsResource.value()?.find(g => g.groupId === id);
        if(chosenGroup) {
            this.isUpdating.set(true);
            this.updateGroupModel.set(chosenGroup);
        }
    }

    protected onUpdate(id: number) {
        this.groupService.updateGroup(id, this.updateGroupModel()).subscribe(g => {
            this.isUpdating.set(false);
            this.groupsResource.reload();
        }, err => {
            alert("Error");
            this.isUpdating.set(false);
        });
    }
}
