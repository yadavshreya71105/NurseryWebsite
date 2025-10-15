import { Component } from '@angular/core';
import { Adminlogin } from '../models/adminlogin';
import { FormsModule } from '@angular/forms';

import { AdminloginService } from '../services/adminlogin.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-adminlogin',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './adminlogin.component.html',
  styleUrl: './adminlogin.component.css'
})
export class AdminloginComponent {
  admlog: Adminlogin = new Adminlogin()
  constructor(private al: AdminloginService, private router: Router) {

  }
  submitdata() {
    this.al.login(this.admlog.emailid, this.admlog.password).subscribe(data => {
      if (data.length > 0)
        alert("Admin login successful")
      localStorage.setItem("aemailid", this.admlog.emailid)
      this.router.navigate(["/"])
    })
  }

}
