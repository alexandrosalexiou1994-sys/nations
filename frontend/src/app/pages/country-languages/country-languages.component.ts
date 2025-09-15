import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { ApiService } from '../../services/api.service';
import { LanguageDto } from '../../models/language.model';

@Component({
  selector: 'app-country-languages',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './country-languages.component.html'
})
export class CountryLanguagesComponent implements OnInit {
  private route = inject(ActivatedRoute);
  private api = inject(ApiService);

  code2 = '';
  languages: LanguageDto[] = [];
  loading = true;
  error?: string;

  ngOnInit(): void {
    this.code2 = (this.route.snapshot.paramMap.get('code2') ?? '').toUpperCase();
    this.api.getLanguagesByCode2(this.code2).subscribe({
      next: rows => { this.languages = rows; this.loading = false; },
      error: err => { this.error = String(err); this.loading = false; }
    });
  }
}
