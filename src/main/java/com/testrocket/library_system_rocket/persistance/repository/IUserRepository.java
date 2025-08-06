package com.testrocket.library_system_rocket.persistance.repository;

import com.testrocket.library_system_rocket.persistance.model.User;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IUserRepository {

    @Insert("INSERT INTO USERS(user_id, username, email, password, first_name, last_name, status, role_id) " +
            "VALUES (seq_user_id.NEXTVAL, #{username}, #{email}, #{password}, #{firstName}, #{lastName}, #{status}, #{roleId})")
    @SelectKey(statement = "SELECT seq_user_id.CURRVAL FROM DUAL", keyProperty = "userId", before = false, resultType = Long.class)
    int save(User user);

    @Update("UPDATE USERS SET username=#{username}, email=#{email}, password=#{password}, " +
            "first_name=#{firstName}, last_name=#{lastName}, status=#{status} WHERE user_id=#{userId}")
    int update(User user);

    @Select("SELECT * FROM USERS")
    List<User> findAll();

    @Select("SELECT * FROM USERS WHERE user_id = #{userId}")
    User findById(@Param("userId") Long userId);

    @Select("SELECT * FROM USERS WHERE username = #{username}")
    User findByUsername(@Param("username") String username);

    @Select("SELECT * FROM USERS WHERE email = #{email}")
    User findByEmail(@Param("email") String email);

    @Delete("DELETE FROM USERS WHERE user_id = #{userId}")
    int deleteById(@Param("userId") Long userId);
}
