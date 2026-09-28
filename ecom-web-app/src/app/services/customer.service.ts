import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, map } from 'rxjs';
import { environment } from '../../environments/environment';
import { Customer, HalCustomersResponse } from '../models/customer.model';

@Injectable({
  providedIn: 'root'
})
export class CustomerService {
  private readonly baseUrl = `${environment.gatewayUrl}/customer-service/api/customers`;

  constructor(private readonly http: HttpClient) {}

  getCustomers(): Observable<Customer[]> {
    return this.http.get<HalCustomersResponse>(this.baseUrl).pipe(
      map((res) => res._embedded?.customers ?? [])
    );
  }
}
