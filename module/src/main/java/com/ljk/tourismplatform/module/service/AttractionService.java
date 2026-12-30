package com.ljk.tourismplatform.module.service;

import com.ljk.tourismplatform.module.entity.Attraction;
import com.ljk.tourismplatform.module.mapper.AttractionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttractionService {

    @Autowired
    private AttractionMapper attractionMapper;

    public Attraction getById(Long id) {
        return attractionMapper.getById(id);
    }

    public List<Attraction> getAll() {
        return attractionMapper.getAll();
    }

    public int create(String images, String chineseName, String englishName, String address,
                      String honor, String openTime, String introduction) {
        Attraction attraction = new Attraction();
        attraction.setImages(images);
        attraction.setChineseName(chineseName);
        attraction.setEnglishName(englishName);
        attraction.setAddress(address);
        attraction.setHonor(honor);
        attraction.setOpenTime(openTime);
        attraction.setIntroduction(introduction);
        long now = System.currentTimeMillis() / 1000;    // 当前时间戳（秒）
        attraction.setCreateTime(now);
        attraction.setUpdateTime(now);
        attraction.setIsDeleted(0);
        return attractionMapper.insert(attraction);
    }

    public int update(Long id, String images, String chineseName, String englishName, String address,
                      String honor, String openTime, String introduction) {
        Attraction attraction = new Attraction();
        attraction.setId(id);
        attraction.setImages(images);
        attraction.setChineseName(chineseName);
        attraction.setEnglishName(englishName);
        attraction.setAddress(address);
        attraction.setHonor(honor);
        attraction.setOpenTime(openTime);
        attraction.setIntroduction(introduction);
        attraction.setUpdateTime(System.currentTimeMillis() / 1000);
        return attractionMapper.update(attraction);
    }

    public int delete(Long id) {
        return attractionMapper.delete(id, System.currentTimeMillis() / 1000);
    }

}
