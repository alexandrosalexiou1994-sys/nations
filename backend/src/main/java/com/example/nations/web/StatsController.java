package com.example.nations.web;

import com.example.nations.model.JoinedStatDto;
import com.example.nations.model.MaxRatioDto;
import com.example.nations.model.PageResult;
import com.example.nations.model.Region;
import com.example.nations.repo.StatsMapper;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class StatsController {

    private final StatsMapper statsMapper;

    public StatsController(StatsMapper statsMapper) {
        this.statsMapper = statsMapper;
    }

    @GetMapping("/regions")
    public List<Region> regions() {
        return statsMapper.findAllRegions();
    }

    @GetMapping("/countries/max-ratio")
    public List<MaxRatioDto> maxGdpPerCapita() {
        return statsMapper.findMaxGdpPerCapita();
    }

    // Paged version
    @GetMapping("/stats")
    public PageResult<JoinedStatDto> stats(
            @RequestParam(required = false) Integer regionId,
            @RequestParam(required = false) Integer fromYear,
            @RequestParam(required = false) Integer toYear,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "25") int size
    ) {
        if (size < 1) size = 25;
        if (size > 500) size = 500;      // guardrail
        if (page < 0) page = 0;

        long total = statsMapper.countJoinedStats(regionId, fromYear, toYear);
        int offset = page * size;

        List<JoinedStatDto> items = total > 0
                ? statsMapper.searchJoinedStatsPaged(regionId, fromYear, toYear, size, offset)
                : List.of();

        return new PageResult<>(items, total, page, size);
    }
}
