import { Component, OnInit } from '@angular/core';
import { CartService } from '../services/cart.service';
import { Cart } from '../models/cart';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-vieworders',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './vieworders.component.html',
  styleUrl: './vieworders.component.css'
})
export class ViewordersComponent implements OnInit {
  carr: Cart[] = []
  constructor(private cs: CartService) { }


  ngOnInit(): void {
    this.cs.getallemps().subscribe(data => {
      if (data.length > 0)
        this.carr = data
    })

  }
}
