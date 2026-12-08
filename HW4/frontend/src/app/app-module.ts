import { NgModule, provideBrowserGlobalErrorListeners } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { AppRoutingModule } from './app-routing-module';
import { App } from './app';
import { StudentComponent } from './components/student-component/student-component';
import { StudentService } from './service/student-service';
import { LoginComponent } from './components/login-component/login-component';
import { FormsModule } from '@angular/forms';
import { ProfileComponent } from './components/profile-component/profile-component';
import {AuthService} from './service/auth-service';

@NgModule({
  declarations: [App,StudentComponent, LoginComponent, ProfileComponent],
  imports: [BrowserModule, AppRoutingModule, FormsModule],
  providers: [provideBrowserGlobalErrorListeners(), StudentService, AuthService],
  bootstrap: [App],
})
export class AppModule {}
