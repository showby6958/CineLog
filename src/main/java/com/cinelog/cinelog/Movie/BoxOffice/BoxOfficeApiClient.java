package com.cinelog.cinelog.Movie.BoxOffice;

import com.cinelog.cinelog.Movie.BoxOffice.dto.BoxOfficeResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;


@RequiredArgsConstructor
@Component
public class BoxOfficeApiClient {

    private final WebClient webClient;

    @Value("${api.kobis.key}")
    private String apiKey;

    // 주간 박스 오피스 조회 (targetDt: 조회 날짜, 필수)
    public BoxOfficeResponseDto getWeeklyBoxOffice(String targetDt) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/boxoffice/searchWeeklyBoxOfficeList.json")
                        .queryParam("key", apiKey)
                        .queryParam("targetDt", targetDt)
                        .queryParam("weekGb", "0") // 주간
                        .build())
                .retrieve()
                .bodyToMono(BoxOfficeResponseDto.class)
                .block();
    }

    // 영화 목록 조회

}
