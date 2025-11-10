package com.cinelog.cinelog.Movie.Detail;

import com.cinelog.cinelog.Movie.Common.MovieApiConfig;
import com.cinelog.cinelog.Movie.Detail.dto.MovieDetailResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@RequiredArgsConstructor
@Component
public class MovieDetailClient {

    private final WebClient webClient;

    @Value("${api.kobis.key}")
    private String apiKey;

    public MovieDetailResponse getMovieDetail(String movieCd) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/movie/searchMovieInfo.json")
                        .queryParam("key", apiKey)
                        .queryParam("movieCd", movieCd)
                        .build())
                .retrieve()
                .bodyToMono(MovieDetailResponse.class)
                .block();
    }

}
