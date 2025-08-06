package com.testrocket.library_system_rocket.service;

import com.testrocket.library_system_rocket.web.dto.response.RoleResponse;
import com.testrocket.library_system_rocket.persistance.model.enums.LibraryRoles;

import java.util.List;

public interface IRoleService {
    List<RoleResponse> getAll();
    RoleResponse getByName(LibraryRoles name);
}
