package com.example.nations.repo;

import com.example.nations.model.JoinedStatDto;
import com.example.nations.model.MaxRatioDto;
import com.example.nations.model.Region;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface StatsMapper {

    @Select("""
        SELECT region_id AS regionId, name, continent_id AS continentId
        FROM regions
        ORDER BY name
    """)
    List<Region> findAllRegions();

    @Select("""
        SELECT c.name,
               c.country_code3 AS countryCode3,
               cs.year,
               cs.population,
               cs.gdp
        FROM countries c
        JOIN country_stats cs ON cs.country_id = c.country_id
        JOIN (
          SELECT s.country_id,
                 MAX(s.gdp / NULLIF(s.population,0)) AS max_ratio
          FROM country_stats s
          GROUP BY s.country_id
        ) mx ON mx.country_id = cs.country_id
        WHERE (cs.gdp / NULLIF(cs.population,0)) = mx.max_ratio
          AND cs.year = (
            SELECT MAX(s2.year)
            FROM country_stats s2
            WHERE s2.country_id = cs.country_id
              AND (s2.gdp / NULLIF(s2.population,0)) = mx.max_ratio
          )
        ORDER BY c.name
    """)
    List<MaxRatioDto> findMaxGdpPerCapita();

    // ---------- Pagination for joined stats ----------

    @Select("""
      <script>
        SELECT COUNT(*) 
        FROM continents cont
        JOIN regions   reg ON reg.continent_id = cont.continent_id
        JOIN countries c   ON c.region_id      = reg.region_id
        JOIN country_stats cs ON cs.country_id = c.country_id
        WHERE 1=1
        <if test="regionId != null">
          AND reg.region_id = #{regionId}
        </if>
        <if test="fromYear != null">
          AND cs.year &gt;= #{fromYear}
        </if>
        <if test="toYear != null">
          AND cs.year &lt;= #{toYear}
        </if>
      </script>
    """)
    long countJoinedStats(@Param("regionId") Integer regionId,
                          @Param("fromYear") Integer fromYear,
                          @Param("toYear") Integer toYear);

    @Select("""
      <script>
        SELECT cont.name AS continent,
               reg.name  AS region,
               c.name    AS country,
               cs.year,
               cs.population,
               cs.gdp
        FROM continents cont
        JOIN regions   reg ON reg.continent_id = cont.continent_id
        JOIN countries c   ON c.region_id      = reg.region_id
        JOIN country_stats cs ON cs.country_id = c.country_id
        WHERE 1=1
        <if test="regionId != null">
          AND reg.region_id = #{regionId}
        </if>
        <if test="fromYear != null">
          AND cs.year &gt;= #{fromYear}
        </if>
        <if test="toYear != null">
          AND cs.year &lt;= #{toYear}
        </if>
        ORDER BY cont.name, reg.name, c.name, cs.year
        LIMIT #{limit} OFFSET #{offset}
      </script>
    """)
    List<JoinedStatDto> searchJoinedStatsPaged(@Param("regionId") Integer regionId,
                                               @Param("fromYear") Integer fromYear,
                                               @Param("toYear") Integer toYear,
                                               @Param("limit") int limit,
                                               @Param("offset") int offset);
}
