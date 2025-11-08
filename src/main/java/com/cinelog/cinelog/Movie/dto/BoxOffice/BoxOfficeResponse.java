package com.cinelog.cinelog.Movie.dto.BoxOffice;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;


@Getter
@AllArgsConstructor
@NoArgsConstructor
// 주간 박스 오피스 루트 JSON 매핑용 "boxOfficeResult"
public class BoxOfficeResponse {
    private BoxOfficeResultDto boxOfficeResult;

}
