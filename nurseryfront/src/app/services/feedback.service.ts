import { Injectable } from '@angular/core';
import url from './serverurl';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Feedback } from '../models/feedback';
@Injectable({
  providedIn: 'root'
})
export class FeedbackService {

  constructor(private http: HttpClient) { }

  getallemps(): Observable<Feedback[]> {
    return this.http.get<Feedback[]>(url + "/feedback")
  }
  addem(ad: Feedback): Observable<Feedback> {
    return this.http.post<Feedback>(url + "/feedback", ad)
  }
  del(id: any): Observable<any> {
    return this.http.delete(url + "/feedback/" + id)
  }
  update(id: any, ad: Feedback): Observable<Feedback> {
    return this.http.put<Feedback>(url + "/feedback/" + id, ad)
  }
  search(id: any): Observable<Feedback> {
    return this.http.get<Feedback>(url + "/feedback/" + id)
  }
  findAllByEmailid(em: any): Observable<Feedback[]> {
    return this.http.get<Feedback[]>(url + "/feedbackem/" + em)
  }
}