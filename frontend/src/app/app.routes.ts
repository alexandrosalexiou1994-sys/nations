import { Routes } from '@angular/router';
import { HomeComponent } from './pages/home/home.component';
import { CountriesComponent } from './pages/countries/countries.component';
import { CountryLanguagesComponent } from './pages/country-languages/country-languages.component';
import { MaxRatioComponent } from './pages/max-ratio/max-ratio.component';
import { StatsComponent } from './pages/stats/stats.component';

export const routes: Routes = [
  { path: '', component: HomeComponent },
  { path: 'countries', component: CountriesComponent },
  { path: 'countries/:code2/languages', component: CountryLanguagesComponent },
  { path: 'max-ratio', component: MaxRatioComponent },
  { path: 'stats', component: StatsComponent },
  { path: '**', redirectTo: '' }
];
