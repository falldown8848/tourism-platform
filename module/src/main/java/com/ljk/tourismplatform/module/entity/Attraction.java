package com.ljk.tourismplatform.module.entity;

import lombok.Data;

@Data
public class Attraction {
    private Long id;
    private String images;
    private String chineseName;
    private String englishName;
    private String address;
    private String honor;
    private String openTime;
    private String introduction;
    private Long createTime;
    private Long updateTime;
    private Integer isDeleted;
}
