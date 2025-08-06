package com.testrocket.library_system_rocket.persistance.repository;

import com.testrocket.library_system_rocket.persistance.model.Category;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ICategoryRepository {

    @Insert("INSERT INTO CATEGORIES(category_id, name, description) " +
            "VALUES (seq_category_id.NEXTVAL, #{name}, #{description})")
    @SelectKey(statement = "SELECT seq_category_id.CURRVAL FROM DUAL", keyProperty = "categoryId", before = false, resultType = Long.class)
    int save(Category category);

    @Update("UPDATE CATEGORIES SET name=#{name}, description=#{description} WHERE category_id=#{categoryId}")
    int update(Category category);

    @Select("SELECT * FROM CATEGORIES")
    List<Category> findAll();

    @Select("SELECT * FROM CATEGORIES WHERE category_id = #{categoryId}")
    Category findById(@Param("categoryId") Long categoryId);

    @Select("SELECT * FROM CATEGORIES WHERE name = #{name}")
    Category findByName(@Param("name") String name);

    @Delete("DELETE FROM CATEGORIES WHERE category_id = #{categoryId}")
    void deleteById(@Param("categoryId") Long categoryId);

    @Select("SELECT CASE WHEN COUNT(*) > 0 THEN 1 ELSE 0 END FROM CATEGORIES WHERE category_id = #{categoryId}")
    boolean existsById(@Param("categoryId") Long categoryId);
}
