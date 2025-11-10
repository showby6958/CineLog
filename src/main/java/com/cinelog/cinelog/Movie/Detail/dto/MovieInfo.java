package com.cinelog.cinelog.Movie.Detail.dto;

import com.cinelog.cinelog.Movie.Detail.dto.subFileds.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class MovieInfo {
    private String movieCd;
    private String movieNm;
    private String movieNmEn;
    private String movieNmOg;
    private String showTm;
    private String prdtYear;
    private String openDt;
    private String prdtStatNm;
    private String typeNm;
    private List<Nation> nations;
    private List<Genre> genres;
    private List<Director> directors;
    private List<Actor> actors;
    private List<ShowType> showTypes;
    private List<Company> companys;
    private List<Audit> audits;
    private List<Staff> staffs;

}
