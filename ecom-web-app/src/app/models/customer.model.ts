export interface Customer {
  id: number;
  name: string;
  email: string;
}

export interface HalCustomersResponse {
  _embedded?: {
    customers: Customer[];
  };
}
