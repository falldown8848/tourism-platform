package com.ljk.tourismplatform.app.domain;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Accessors(chain = true)
public class AttractionInfoVO {
    private List<String> images;
    private String chineseName;
    private String englishName;
    private String address;
    private String honor;
    private String openTime;
    private String introduction;
}
