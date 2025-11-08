package com.cinelog.cinelog.Movie.dto.BoxOffice;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@NoArgsConstructor
@AllArgsConstructor
// 주간 박스 오피스 JSON의 "weeklyBoxOfficeList" List 매핑용
public class BoxOfficeResultDto {
    private List<BoxOfficeMovieDto> weeklyBoxOfficeList;
}
