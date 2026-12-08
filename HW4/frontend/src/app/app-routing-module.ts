import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import {StudentComponent} from './components/student-component/student-component';
import {ProfileComponent} from './components/profile-component/profile-component';
import {LoginComponent} from './components/login-component/login-component';

const routes: Routes = [
    {path: '', redirectTo: '/students', pathMatch: 'full'},
    {path: 'profile', component: ProfileComponent},
    {path: 'students', component: StudentComponent},
    {path: 'login', component: LoginComponent},
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
