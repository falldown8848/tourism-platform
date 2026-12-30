package com.ljk.tourismplatform.app.domain;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Accessors(chain = true)
public class AttractionListVO {
    private List<AttractionListFeedVO> list;
}
