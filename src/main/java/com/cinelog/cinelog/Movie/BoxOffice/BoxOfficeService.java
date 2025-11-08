package com.cinelog.cinelog.Movie.BoxOffice;

import com.cinelog.cinelog.Movie.BoxOffice.dto.BoxOfficeMovieDto;
import com.cinelog.cinelog.Movie.BoxOffice.dto.BoxOfficeResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BoxOfficeService {

    private final BoxOfficeApiClient boxOfficeApiClient;

    public List<BoxOfficeMovieDto> getWeeklyBoxOffice(String targetDt) {

        BoxOfficeResponseDto response = boxOfficeApiClient.getWeeklyBoxOffice(targetDt);
        return response.getBoxOfficeResult()
                .getWeeklyBoxOfficeList()
                .stream()
                .map(movie -> new BoxOfficeMovieDto(
                        movie.getMovieCd(),
                        movie.getMovieNm(),
                        movie.getOpenDt(),
                        movie.getRank(),
                        movie.getAudiAcc()
                )).toList();
    }
}
