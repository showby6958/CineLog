package com.cinelog.cinelog.Movie.Detail.dto.subFileds;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class Company {
    private String companyCd;
    private String companyNm;
    private String companyNmEn;
    private String companyPartNm;
}
