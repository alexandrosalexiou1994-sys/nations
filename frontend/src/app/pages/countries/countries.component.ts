import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { ApiService } from '../../services/api.service';
import { Country } from '../../models/country.model';

@Component({
  selector: 'app-countries',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './countries.component.html'
})
export class CountriesComponent implements OnInit {
  private api = inject(ApiService);
  countries: Country[] = [];
  loading = true;
  error?: string;

  ngOnInit(): void {
    this.api.getCountries().subscribe({
      next: rows => { this.countries = rows; this.loading = false; },
      error: err => { this.error = String(err); this.loading = false; }
    });
  }
}
