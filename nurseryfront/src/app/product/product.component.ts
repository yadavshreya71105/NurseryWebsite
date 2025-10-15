import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Product } from '../models/product';
import { ProductService } from '../services/product.service';

@Component({
  selector: 'app-product',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './product.component.html',
  styleUrl: './product.component.css'
})
export class ProductComponent {
  product: Product = new Product()

  constructor(private ps: ProductService) { }

  submitdata() {
    this.ps.addem(this.product).subscribe(data => {
      if (data != null)
        alert("Product added successfully")
    })
  }

}
