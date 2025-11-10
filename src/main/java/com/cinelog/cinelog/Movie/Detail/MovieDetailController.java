package com.cinelog.cinelog.Movie.Detail;

import com.cinelog.cinelog.Movie.Detail.dto.SimpleMovieDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/movie")
@RequiredArgsConstructor
public class MovieDetailController {

    private final MovieDetailService movieDetailService;

    @GetMapping("/simple/detail")
    public SimpleMovieDto getSimpleDetail(@RequestParam String movieCd) {
        return movieDetailService.getSimpleDetail(movieCd);
    }
}
