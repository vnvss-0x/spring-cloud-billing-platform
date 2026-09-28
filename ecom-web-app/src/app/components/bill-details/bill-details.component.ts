import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { Bill } from '../../models/bill.model';
import { BillingService } from '../../services/billing.service';

@Component({
  selector: 'app-bill-details',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './bill-details.component.html'
})
export class BillDetailsComponent implements OnInit {
  bill?: Bill;
  errorMessage = '';

  constructor(
    private readonly route: ActivatedRoute,
    private readonly billingService: BillingService
  ) {}

  ngOnInit(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    if (id) {
      this.billingService.getBillById(id).subscribe({
        next: (data) => (this.bill = data),
        error: (err) => (this.errorMessage = err.message || 'Failed to load bill details')
      });
    }
  }

  get totalAmount(): number {
    if (!this.bill?.productItems) {
      return 0;
    }
    return this.bill.productItems.reduce(
      (sum, item) => sum + item.unitPrice * item.quantity,
      0
    );
  }
}
