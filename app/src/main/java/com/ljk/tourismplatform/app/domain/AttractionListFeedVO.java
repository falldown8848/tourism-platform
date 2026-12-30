package com.ljk.tourismplatform.app.domain;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class AttractionListFeedVO {
    private Long attractionId;
    private String image;
    private String chineseName;
    private String englishName;
    private String honor;
}
