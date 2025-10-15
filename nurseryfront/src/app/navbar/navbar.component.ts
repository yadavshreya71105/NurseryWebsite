import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { Router, RouterLink } from '@angular/router';


@Component({
  selector: 'app-navbar',
  standalone: true,
  imports: [RouterLink, CommonModule],
  templateUrl: './navbar.component.html',
  styleUrls: ['./navbar.component.css']
})
export class NavbarComponent implements OnInit {
  usertype = "guest"
  constructor(private router: Router) {

  }
  ngOnInit(): void {
    this.router.events.subscribe((val: any) => {
      if (val.url) {
        var semail = localStorage.getItem("semailid")
        if (semail != null) {
          this.usertype = "Customer";
        } else {
          var aemailid = localStorage.getItem("aemailid")
          if (aemailid != null) {
            this.usertype = "admin"
          }
          else {
            this.usertype = "guest";
          }
        }
      }
    })

  }
  slogout() {
    localStorage.removeItem("semailid")
    this.router.navigate(["/login"])
  }
  alogout() {
    localStorage.removeItem("aemailid")
    this.router.navigate(["/login"])
  }

}

