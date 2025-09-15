import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ApiService } from '../../services/api.service';
import { MaxRatioDto } from '../../models/max-ratio.model';

@Component({
  selector: 'app-max-ratio',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './max-ratio.component.html'
})
export class MaxRatioComponent implements OnInit {
  private api = inject(ApiService);
  rows: MaxRatioDto[] = [];
  loading = true;
  error?: string;

  ngOnInit(): void {
    this.api.getMaxGdpPerCapita().subscribe({
      next: r => { this.rows = r; this.loading = false; },
      error: e => { this.error = String(e); this.loading = false; }
    });
  }
}
