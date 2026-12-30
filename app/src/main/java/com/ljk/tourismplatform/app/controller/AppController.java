package com.ljk.tourismplatform.app.controller;

import com.ljk.tourismplatform.app.domain.AttractionInfoVO;
import com.ljk.tourismplatform.app.domain.AttractionListFeedVO;
import com.ljk.tourismplatform.app.domain.AttractionListVO;
import com.ljk.tourismplatform.module.entity.Attraction;
import com.ljk.tourismplatform.module.service.AttractionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
public class AppController {
    @Autowired
    private AttractionService attractionService;

    @RequestMapping("/attraction/info")
    public AttractionInfoVO info(@RequestParam("attractionId") Long attractionId) {
        Attraction attraction = attractionService.getById(attractionId);
        String images = attraction.getImages();
        AttractionInfoVO attractionInfoVO = new AttractionInfoVO()
                .setImages(Arrays.asList(images.split("\\$")))
                .setChineseName(attraction.getChineseName())
                .setEnglishName(attraction.getEnglishName())
                .setAddress(attraction.getAddress())
                .setHonor(attraction.getHonor())
                .setOpenTime(attraction.getOpenTime())
                .setIntroduction(attraction.getIntroduction());
        return attractionInfoVO;
    }

    @RequestMapping("/attraction/list")
    public AttractionListVO all() {
        List<Attraction> attractions = attractionService.getAll();
        List<AttractionListFeedVO> list = new ArrayList<>();
        for (Attraction attraction : attractions) {
            AttractionListFeedVO attractionListFeedVO = new AttractionListFeedVO()
                    .setAttractionId(attraction.getId())
                    .setImage(attraction.getImages().split("\\$")[0])
                    .setChineseName(attraction.getChineseName())
                    .setEnglishName(attraction.getEnglishName())
                    .setHonor(attraction.getHonor());
            list.add(attractionListFeedVO);
        }
        AttractionListVO attractionListVO = new AttractionListVO();
        attractionListVO.setList(list);
        return attractionListVO;
    }
}
