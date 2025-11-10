package com.cinelog.cinelog.Movie.Detail.dto;

import com.cinelog.cinelog.Movie.Detail.dto.subFileds.Nation;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class SimpleMovieDto {
    private String movieNm;
    private String movieNmEn;
    private List<Nation> nations;
    private String openDt;

    public String getNationNm() {
        return (nations !=null && !nations.isEmpty())
                ? nations.get(0).getNationNm()
                : "X";
    }
}