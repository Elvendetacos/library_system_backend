package com.testrocket.library_system_rocket.persistance.repository;

import com.testrocket.library_system_rocket.persistance.model.Role;
import com.testrocket.library_system_rocket.persistance.model.enums.LibraryRoles;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IRoleRepository {

    @Insert("INSERT INTO ROLES(role_id, name) VALUES (seq_role_id.NEXTVAL, #{name})")
    @SelectKey(statement = "SELECT seq_role_id.CURRVAL FROM DUAL", keyProperty = "roleId", before = false, resultType = Long.class)
    int save(Role role);

    @Update("UPDATE ROLES SET name=#{name} WHERE role_id=#{roleId}")
    int update(Role role);

    @Select("SELECT * FROM ROLES")
    List<Role> findAll();

    @Select("SELECT * FROM ROLES WHERE role_id = #{roleId}")
    Role findById(@Param("roleId") Long roleId);

    @Select("SELECT * FROM ROLES WHERE name = #{name}")
    Role findByName(@Param("name") LibraryRoles name);

    @Select("SELECT r.* FROM ROLES r INNER JOIN User_Role ur ON r.role_id = ur.role_id WHERE ur.user_id = #{userId}")
    List<Role> findByUserId(@Param("userId") Long userId);

    @Delete("DELETE FROM ROLES WHERE role_id = #{roleId}")
    int deleteById(@Param("roleId") Long roleId);
}
