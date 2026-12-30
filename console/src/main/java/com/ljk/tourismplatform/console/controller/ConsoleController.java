package com.ljk.tourismplatform.console.controller;

import com.ljk.tourismplatform.module.service.AttractionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ConsoleController {
    @Autowired
    private AttractionService attractionService;

    @RequestMapping("/attraction/add")
    public String create(@RequestParam("images") String images,
                         @RequestParam("chineseName") String chineseName,
                         @RequestParam("englishName") String englishName,
                         @RequestParam("address") String address,
                         @RequestParam("honor") String honor,
                         @RequestParam("openTime") String openTime,
                         @RequestParam("introduction") String introduction) {
        return 1 == attractionService.create(images, chineseName, englishName, address, honor, openTime, introduction)
                ? "成功" : "失败";
    }

    @RequestMapping("/attraction/update")
    public String update(@RequestParam("attractionId") Long attractionId,
                         @RequestParam("images") String images,
                         @RequestParam("chineseName") String chineseName,
                         @RequestParam("englishName") String englishName,
                         @RequestParam("address") String address,
                         @RequestParam("honor") String honor,
                         @RequestParam("openTime") String openTime,
                         @RequestParam("introduction") String introduction) {
        return 1 == attractionService.update(attractionId, images, chineseName, englishName, address, honor, openTime, introduction)
                ? "成功" : "失败";
    }

    @RequestMapping("/attraction/delete")
    public String delete(@RequestParam("attractionId") Long attractionId) {
        return 1 == attractionService.delete(attractionId) ? "成功" : "失败";
    }
}
