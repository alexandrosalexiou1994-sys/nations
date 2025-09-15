package com.example.nations.repo;

import com.example.nations.model.Country;
import com.example.nations.model.LanguageDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface CountryMapper {

    @Select("""
        SELECT
          country_id   AS id,
          name,
          area,
          country_code2 AS countryCode2,
          country_code3 AS countryCode3,
          region_id     AS regionId
        FROM countries
        ORDER BY name
    """)
    List<Country> findAll();

    // Task 1b — languages by country (using country_code2)
    @Select("""
        SELECT l.language_id AS languageId,
               l.language    AS language,
               cl.official   AS official
        FROM languages l
        JOIN country_languages cl ON cl.language_id = l.language_id
        JOIN countries c          ON c.country_id   = cl.country_id
        WHERE c.country_code2 = #{code2}
        ORDER BY l.language
    """)
    List<LanguageDto> findLanguagesByCountryCode2(@Param("code2") String code2);

    // (Optional) languages by country_id, if you prefer IDs
    @Select("""
        SELECT l.language_id AS languageId,
               l.language    AS language,
               cl.official   AS official
        FROM languages l
        JOIN country_languages cl ON cl.language_id = l.language_id
        WHERE cl.country_id = #{countryId}
        ORDER BY l.language
    """)
    List<LanguageDto> findLanguagesByCountryId(@Param("countryId") Integer countryId);
}
