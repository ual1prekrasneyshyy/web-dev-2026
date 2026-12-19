import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import {StudentComponent} from './components/student-component/student-component';
import {ProfileComponent} from './components/profile-component/profile-component';
import {LoginComponent} from './components/login-component/login-component';
import {HomeComponent} from './components/home-component/home-component';
import {RegisterComponent} from './components/register-component/register-component';
import {authenticationGuardGuard} from './guards/authentication-guard-guard';
import {anonymousGuardGuard} from './guards/anonymous-guard-guard';
import {CourseComponent} from './components/course-component/course-component';
import {GroupComponent} from './components/group-component/group-component';

const routes: Routes = [
    {path: '', component: HomeComponent},
    {path: 'profile', component: ProfileComponent, canActivate: [authenticationGuardGuard]},
    {path: 'students', component: StudentComponent, canActivate: [authenticationGuardGuard]},
    {path: 'login', component: LoginComponent, canActivate: [anonymousGuardGuard]},
    {path: 'register', component: RegisterComponent, canActivate: [anonymousGuardGuard]},
    {path: 'courses', component: CourseComponent},
    {path: 'groups', component: GroupComponent}
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
