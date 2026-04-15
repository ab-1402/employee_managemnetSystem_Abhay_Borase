import { Component } from '@angular/core';
import { Router } from '@angular/router';

@Component({
  selector: 'app-admin-login',
  templateUrl: './admin-login.component.html'
})
export class AdminLoginComponent {

  email: string = '';
  password: string = '';

  isRegisterMode: boolean = false;

  constructor(private router: Router) {}

  // 🔐 LOGIN
  login() {
    const storedUser = JSON.parse(localStorage.getItem('adminUser') || '{}');

    if (
      this.email === storedUser.email &&
      this.password === storedUser.password
    ) {
      localStorage.setItem('login', 'true');
      alert("Login Successful!");
      window.location.href = '/home';
    } else {
      alert("Invalid credentials!");
    }
  }

  // 📝 REGISTER
  register() {
    const user = {
      email: this.email,
      password: this.password
    };

    localStorage.setItem('adminUser', JSON.stringify(user));

    alert("Registration Successful! Now login.");

    this.isRegisterMode = false;
    this.email = '';
    this.password = '';
  }

  toggleMode() {
    this.isRegisterMode = !this.isRegisterMode;
  }
}