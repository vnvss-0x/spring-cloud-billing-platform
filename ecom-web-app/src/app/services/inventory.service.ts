import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, map } from 'rxjs';
import { environment } from '../../environments/environment';
import { HalProductsResponse, Product } from '../models/product.model';

@Injectable({
  providedIn: 'root'
})
export class InventoryService {
  private readonly baseUrl = `${environment.gatewayUrl}/inventory-service/api/products`;

  constructor(private readonly http: HttpClient) {}

  getProducts(): Observable<Product[]> {
    return this.http.get<HalProductsResponse>(this.baseUrl).pipe(
      map((res) => res._embedded?.products ?? [])
    );
  }
}
