package com.ljk.tourismplatform.module.mapper;

import com.ljk.tourismplatform.module.entity.Attraction;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface AttractionMapper {

    @Select("SELECT * FROM attraction WHERE id = #{id} AND is_deleted = 0")
    Attraction getById(@Param("id") Long id);

    @Select("SELECT * FROM attraction WHERE is_deleted = 0")
    List<Attraction> getAll();

    int insert(@Param("attraction") Attraction attraction);
    int update(@Param("attraction") Attraction attraction);

    @Update("UPDATE attraction SET is_deleted = 1, update_time = #{updateTime} WHERE id = #{id}")
    int delete(@Param("id") Long id, @Param("updateTime") Long updateTime);
}
