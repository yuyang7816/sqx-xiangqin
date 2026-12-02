package com.sqx.modules.preciseSearch.vo;

import lombok.Data;

import java.util.List;

@Data
public class PreciseSearchQuery {
    private Integer page;
    private Integer limit;
    private Long excludeUserId;
    private Integer ageMin;
    private Integer ageMax;
    private Double heightMin;
    private Double heightMax;
    private List<String> incomes;
    private List<String> educations;
    private String locationProvince;
    private String locationCity;
    private Integer photoFirst;
    private Integer newestFirst;
    private List<String> careers;
    private List<String> hukous;
    private List<Integer> houses;
    private List<Integer> cars;
    private List<Integer> marriages;
}
