import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Feedback } from '../models/feedback';
import { FeedbackService } from '../services/feedback.service';




@Component({
  selector: 'app-feedback',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './feedback.component.html',
  styleUrl: './feedback.component.css'
})
export class FeedbackComponent {
  fb: Feedback = new Feedback()
  constructor(private fbs: FeedbackService) { }
  submitdata() {
    this.fbs.addem(this.fb).subscribe(data => {
      if (data != null)
        alert("Feedback is submitted")
    })
  }

}

