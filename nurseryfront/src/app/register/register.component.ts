import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Register } from '../models/register';
import { RegisterService } from '../services/register.service';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './register.component.html',
  styleUrls: ['./register.component.css']
})
export class RegisterComponent {
  reg: Register = new Register()

  constructor(private rs: RegisterService) { }

  submitdata() {
    this.rs.addem(this.reg).subscribe(data => {
      if (data != null)
        alert("Registration is successful")
    })
  }

}
