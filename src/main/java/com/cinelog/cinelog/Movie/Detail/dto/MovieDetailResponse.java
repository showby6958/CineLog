package com.cinelog.cinelog.Movie.Detail.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true) // JSON 파싱 시 없는 필드 무시
public class MovieDetailResponse {
    private MovieInfoResult movieInfoResult;

    @Getter
    @Setter
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class MovieInfoResult {
        private MovieInfo movieInfo;
    }
}
