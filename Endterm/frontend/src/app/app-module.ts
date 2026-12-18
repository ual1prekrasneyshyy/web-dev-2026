import { inject, NgModule, provideBrowserGlobalErrorListeners } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { AppRoutingModule } from './app-routing-module';
import { App } from './app';
import { StudentComponent } from './components/student-component/student-component';
import { StudentService } from './service/student-service';
import { LoginComponent } from './components/login-component/login-component';
import { FormsModule } from '@angular/forms';
import { ProfileComponent } from './components/profile-component/profile-component';
import { AuthService } from './service/auth-service';
import { FormField } from '@angular/forms/signals';
import { RegisterComponent } from './components/register-component/register-component';
import { HomeComponent } from './components/home-component/home-component';
import { GroupComponent } from './components/group-component/group-component';
import { CourseComponent } from './components/course-component/course-component';

@NgModule({
  declarations: [
    App,
    StudentComponent,
    LoginComponent,
    ProfileComponent,
    RegisterComponent,
    HomeComponent,
    GroupComponent,
    CourseComponent,
  ],
  imports: [BrowserModule, AppRoutingModule, FormsModule, FormField],
  providers: [provideBrowserGlobalErrorListeners(), StudentService, AuthService],
  bootstrap: [App],
})
export class AppModule {}
