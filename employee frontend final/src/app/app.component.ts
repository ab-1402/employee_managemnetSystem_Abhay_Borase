import { Component } from '@angular/core';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html'
})
export class AppComponent {

  isLoggedIn: boolean = false;

  ngOnInit() {
    this.isLoggedIn = localStorage.getItem('login') === 'true';
  }

  logout() {
    localStorage.removeItem('login');
    this.isLoggedIn = false;
    alert("Logged out!");
  }
}