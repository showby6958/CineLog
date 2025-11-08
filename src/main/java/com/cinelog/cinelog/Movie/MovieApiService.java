package com.cinelog.cinelog.Movie;

import com.cinelog.cinelog.Movie.dto.BoxOffice.BoxOfficeMovieDto;
import com.cinelog.cinelog.Movie.dto.BoxOffice.BoxOfficeResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieApiService {

    private final MovieApiClient movieApiClient;

    public List<BoxOfficeMovieDto> getWeeklyBoxOffice(String targetDt) {

        BoxOfficeResponse response = movieApiClient.getWeeklyBoxOffice(targetDt);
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
