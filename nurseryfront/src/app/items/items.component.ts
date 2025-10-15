import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { Product } from '../models/product';
import { ProductService } from '../services/product.service';
import { Router } from '@angular/router';
@Component({
  selector: 'app-items',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './items.component.html',
  styleUrl: './items.component.css'
})
export class ItemsComponent implements OnInit {
  p: Product[] = []
  semail = localStorage.getItem('semailid')
  constructor(private ps: ProductService, private router: Router) { }

  ngOnInit(): void {
    this.ps.getallemps().subscribe(data => {
      if (data.length > 0) {
        this.p = data
        console.log(this.p)


      }
    })
  }
  gotocart(product: Product) {
    const emailid = localStorage.getItem('semailid') || '';

    // Create a new object combining product + emailid
    const productWithEmail = { ...product, emailid };

    this.router.navigate(['/cart'], { state: { product: productWithEmail } });

  }
  showitems(category: any) {
    this.ps.getallemps().subscribe(data => {
      if (data.length > 0) {
        this.p = data
        this.p = this.p.filter(i => i.category == category)
        console.log(this.p)


      }
    })

  }
}
