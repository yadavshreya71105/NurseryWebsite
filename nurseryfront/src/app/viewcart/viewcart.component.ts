import { Component, OnInit } from '@angular/core';
import { Cart } from '../models/cart';
import { CartService } from '../services/cart.service';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-viewcart',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './viewcart.component.html',
  styleUrl: './viewcart.component.css'
})
export class ViewcartComponent implements OnInit {
  carr: Cart[] = []
  constructor(private cs: CartService) { }


  ngOnInit(): void {
    this.cs.getallemps().subscribe(data => {
      if (data.length > 0)
        this.carr = data
    })

  }
}