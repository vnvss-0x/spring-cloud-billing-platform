export interface Product {
  id: string;
  name: string;
  price: number;
  quantity: number;
}

export interface HalProductsResponse {
  _embedded?: {
    products: Product[];
  };
}
