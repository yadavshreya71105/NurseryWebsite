import { Injectable } from '@angular/core';
import url from './serverurl';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Product } from '../models/product';

@Injectable({
  providedIn: 'root'
})
export class ProductService {

  constructor(private http: HttpClient) { }

  getallemps(): Observable<Product[]> {
    return this.http.get<Product[]>(url + "/product")
  }
  addem(ad: Product): Observable<Product> {
    return this.http.post<Product>(url + "/product", ad)
  }
  del(id: any): Observable<any> {
    return this.http.delete(url + "/product/" + id)
  }
  update(id: any, ad: Product): Observable<Product> {
    return this.http.put<Product>(url + "/product/" + id, ad)
  }
  search(id: any): Observable<Product> {
    return this.http.get<Product>(url + "/product/" + id)
  }
  findAllByEmailid(pr: any): Observable<Product[]> {
    return this.http.get<Product[]>(url + "/product/" + pr)
  }
}
