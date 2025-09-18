package com.novel.mapper;

import com.novel.pojo.Novel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface CategoryMapper {

    @Select("select novel.* from novel left join category c on novel.category_id =  c.id" +
            " where c.id=#{categoryId}")
    List<Novel> getCategory(int categoryId);
}
