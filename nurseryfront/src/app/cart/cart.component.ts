import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { CartService } from '../services/cart.service';

import { Cart } from '../models/cart';

@Component({
  selector: 'app-cart',
  standalone: true,
  imports: [FormsModule, CommonModule],
  templateUrl: './cart.component.html',
  styleUrl: './cart.component.css'
})
export class CartComponent {
  product: any;

  constructor(private router: Router, private cs: CartService) {
    const nav = this.router.getCurrentNavigation();
    this.product = nav?.extras?.state?.['product'];

    if (!this.product) {
      // Handle the case where no product was passed
      this.product = {
        pname: '',
        category: '',
        price: '',
        quantity: 1,
        amount: '',
        emailid: localStorage.getItem('semailid') || ''
      };
    }
  }

  get amount() {
    const price = parseFloat(this.product.price);
    const quantity = parseInt(this.product.quantity);
    return isNaN(price) || isNaN(quantity) ? 0 : price * quantity;
  }


  c: Cart = new Cart()

  submitToCart() {
    // Assign form values from product to Cart object
    this.c.emailid = this.product.emailid;
    this.c.pname = this.product.pname;
    this.c.category = this.product.category;
    this.c.price = parseInt(this.product.price);
    this.c.quantity = parseInt(this.product.quantity);
    this.c.amount = this.amount;

    console.log("Submitting cart:", this.c); // ✅ Debug log

    this.cs.addem(this.c).subscribe({
      next: (data) => {
        alert("Order is placed");
      },
      error: (err) => {
        console.error("Error submitting cart:", err); // ✅ See actual error
        alert("Failed to add to cart. Check form and try again.");
      }
    });
  }
}

