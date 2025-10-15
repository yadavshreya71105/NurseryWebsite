import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-contact',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './contact.component.html',
  styleUrl: './contact.component.css'
})
export class ContactComponent {
  form = {
    name: '',
    phone: '',
    email: '',
    message: ''
  };

  onSubmit() {
    console.log('Form Data:', this.form);
    alert('Your message has been sent successfully!');
  }
}
