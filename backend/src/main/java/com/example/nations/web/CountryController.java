package com.example.nations.web;

import com.example.nations.model.Country;
import com.example.nations.model.LanguageDto;
import com.example.nations.repo.CountryMapper;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/countries")
public class CountryController {

    private final CountryMapper countryMapper;

    public CountryController(CountryMapper countryMapper) {
        this.countryMapper = countryMapper;
    }

    @GetMapping
    public List<Country> all() {
        return countryMapper.findAll();
    }

    // Task 1b — by country_code2 (e.g., /api/countries/GR/languages)
    @GetMapping("/{code2}/languages")
    public List<LanguageDto> languagesByCode2(@PathVariable String code2) {
        return countryMapper.findLanguagesByCountryCode2(code2.toUpperCase());
    }

    // (Optional) by country_id: /api/countries/id/123/languages
    @GetMapping("/id/{countryId}/languages")
    public List<LanguageDto> languagesById(@PathVariable Integer countryId) {
        return countryMapper.findLanguagesByCountryId(countryId);
    }
}
