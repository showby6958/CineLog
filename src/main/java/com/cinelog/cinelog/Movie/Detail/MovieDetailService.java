package com.cinelog.cinelog.Movie.Detail;

import com.cinelog.cinelog.Movie.Common.MovieApiConfig;
import com.cinelog.cinelog.Movie.Detail.dto.MovieDetailResponse;
import com.cinelog.cinelog.Movie.Detail.dto.MovieInfo;
import com.cinelog.cinelog.Movie.Detail.dto.SimpleMovieDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Slf4j
@Service
@RequiredArgsConstructor
public class MovieDetailService {

    private final WebClient webClient;
    private final MovieApiConfig movieApiConfig;
    private final MovieDetailClient movieDetailClient;
    private final ObjectMapper objectMapper;

    public SimpleMovieDto getSimpleDetail(String movieCd) {
        MovieDetailResponse response = movieDetailClient.getMovieDetail(movieCd);

        MovieInfo movieInfo = response.getMovieInfoResult().getMovieInfo();

        SimpleMovieDto dto = objectMapper.convertValue(movieInfo, SimpleMovieDto.class);

        log.info("변환 결과: {}", dto.getMovieNm());
        log.info("국가: {}", dto.getNationNm());

        return dto;
    }
}
