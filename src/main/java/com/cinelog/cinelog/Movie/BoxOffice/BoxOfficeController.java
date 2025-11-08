package com.cinelog.cinelog.Movie.BoxOffice;

import com.cinelog.cinelog.Movie.BoxOffice.dto.BoxOfficeMovieDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/movie")
@RequiredArgsConstructor
public class BoxOfficeController {

    private final BoxOfficeService boxOfficeService;

    // 리턴형식: BoxOfficeMovieDto로 만든 JSON
    @GetMapping("/boxoffice/weekly")
    public List<BoxOfficeMovieDto> getWeeklyBoxOffice(@RequestParam String targetDt) {
        return boxOfficeService.getWeeklyBoxOffice(targetDt);
    }

}
