package com.cinelog.cinelog.Movie.dto.BoxOffice;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;


@Getter
@NoArgsConstructor
@AllArgsConstructor
// 주간 박스 오피스 JSON 에서 내가 가져와 쓸 객체 Dto
public class BoxOfficeMovieDto {

    private String movieCd;
    private String movieNm;
    private String openDt;
    private String rank;
    private String audiAcc;
}
