package com.cinelog.cinelog.Movie.Detail.dto.subFileds;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class Actor {
    private String peopleNm;
    private String peopleNmEn;
    private String cast;
    private String castEn;
}
