import { Injectable } from '@angular/core';
import {Observable} from "rxjs";
import {HttpClient} from "@angular/common/http";

@Injectable({
  providedIn: 'root'
})
export class ApplyServiceService {

  private apiUrl  ='http://localhost:8080/api/applications'

  constructor( private http : HttpClient) { }

  submitApplication(formData : FormData):Observable<any>{
    return this.http.post(this.apiUrl, formData);
  }

}
