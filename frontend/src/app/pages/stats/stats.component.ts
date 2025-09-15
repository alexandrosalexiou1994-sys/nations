import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import {  } from '@angular/forms';
import { ApiService } from '../../services/api.service';
import { Region } from '../../models/region.model';
import { JoinedStatDto } from '../../models/joined-stat.model';
import { ReactiveFormsModule, FormBuilder, Validators, AbstractControl, ValidationErrors } from '@angular/forms';

@Component({
  selector: 'app-stats',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './stats.component.html'
})
export class StatsComponent implements OnInit {
  private api = inject(ApiService);
  private fb = inject(FormBuilder);

  regions: Region[] = [];
  rows: JoinedStatDto[] = [];
  loading = false;
  error?: string;

  // pagination state
  page = 0;
  size = 25;
  total = 0;

  form = this.fb.group({
    regionId: [''],
    fromYear: [''],
    toYear: ['']
  });

  ngOnInit(): void {
    this.api.getRegions().subscribe({ next: r => this.regions = r });
    this.search(true);
  }

  private fetch(): void {
    this.loading = true; this.error = undefined;
    const v = this.form.value;
    const regionId = v.regionId ? Number(v.regionId) : null;
    const fromYear = v.fromYear ? Number(v.fromYear) : null;
    const toYear   = v.toYear ? Number(v.toYear) : null;

    this.api.searchStats({ regionId, fromYear, toYear, page: this.page, size: this.size })
      .subscribe({
        next: res => {
          this.rows = res.items;
          this.total = res.total;
          this.page  = res.page;
          this.size  = res.size;
          this.loading = false;
        },
        error: err => { this.error = String(err); this.loading = false; }
      });
  }

  search(resetPage = false): void {
    if (resetPage) this.page = 0;
    this.fetch();
  }

  clear(): void {
    this.form.reset();
    this.page = 0;
    this.fetch();
  }

  // pagination helpers
  pagesTotal(): number {
    return Math.max(1, Math.ceil(this.total / this.size));
  }

  prev(): void {
    if (this.page > 0) { this.page--; this.fetch(); }
  }

  next(): void {
    if (this.page + 1 < this.pagesTotal()) { this.page++; this.fetch(); }
  }

  changeSize(newSize: string): void {
    const parsed = Number(newSize);
    if (!isNaN(parsed) && parsed > 0) {
      this.size = parsed;
      this.page = 0;
      this.fetch();
    }
  }
}
