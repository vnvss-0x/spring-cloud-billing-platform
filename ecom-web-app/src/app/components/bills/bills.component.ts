import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { Bill } from '../../models/bill.model';
import { BillingService } from '../../services/billing.service';

@Component({
  selector: 'app-bills',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './bills.component.html'
})
export class BillsComponent implements OnInit {
  bills: Bill[] = [];
  errorMessage = '';

  constructor(private readonly billingService: BillingService) {}

  ngOnInit(): void {
    this.billingService.getBills().subscribe({
      next: (data) => (this.bills = data),
      error: (err) => (this.errorMessage = err.message || 'Failed to load bills')
    });
  }
}
