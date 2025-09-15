import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../environment';
import { Observable } from 'rxjs';
import { Country } from '../models/country.model';
import { LanguageDto } from '../models/language.model';
import { Region } from '../models/region.model';
import { MaxRatioDto } from '../models/max-ratio.model';
import { PageResult } from '../models/page.model';
import { JoinedStatDto } from '../models/joined-stat.model';

@Injectable({ providedIn: 'root' })
export class ApiService {
  private http = inject(HttpClient);
  private base = environment.apiBaseUrl;

  getCountries(): Observable<Country[]> {
    return this.http.get<Country[]>(`${this.base}/countries`);
  }

  getLanguagesByCode2(code2: string): Observable<LanguageDto[]> {
    return this.http.get<LanguageDto[]>(`${this.base}/countries/${code2}/languages`);
  }

  getRegions(): Observable<Region[]> {
    return this.http.get<Region[]>(`${this.base}/regions`);
  }

  getMaxGdpPerCapita(): Observable<MaxRatioDto[]> {
    return this.http.get<MaxRatioDto[]>(`${this.base}/countries/max-ratio`);
  }


searchStats(params: {
  regionId?: number | null; fromYear?: number | null; toYear?: number | null;
  page?: number; size?: number;
}) {
  const q = new URLSearchParams();
  if (params.regionId != null) q.set('regionId', String(params.regionId));
  if (params.fromYear != null) q.set('fromYear', String(params.fromYear));
  if (params.toYear != null)   q.set('toYear', String(params.toYear));
  if (params.page != null)     q.set('page', String(params.page));
  if (params.size != null)     q.set('size', String(params.size));
  const qs = q.toString();
  return this.http.get<PageResult<JoinedStatDto>>(`${this.base}/stats${qs ? `?${qs}` : ''}`);
}

}
