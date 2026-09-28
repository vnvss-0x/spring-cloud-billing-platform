import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, map } from 'rxjs';
import { environment } from '../../environments/environment';
import { Bill, HalBillsResponse } from '../models/bill.model';

@Injectable({
  providedIn: 'root'
})
export class BillingService {
  private readonly baseUrl = `${environment.gatewayUrl}/billing-service`;

  constructor(private readonly http: HttpClient) {}

  getBills(): Observable<Bill[]> {
    return this.http.get<HalBillsResponse>(`${this.baseUrl}/api/bills`).pipe(
      map((res) => res._embedded?.bills ?? [])
    );
  }

  getBillById(id: number): Observable<Bill> {
    return this.http.get<Bill>(`${this.baseUrl}/bills/${id}`);
  }
}
