package com.testrocket.library_system_rocket.web.controller;

import com.testrocket.library_system_rocket.service.IRoleService;
import com.testrocket.library_system_rocket.web.dto.response.RoleResponse;
import com.testrocket.library_system_rocket.persistance.model.enums.LibraryRoles;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    @Autowired
    private IRoleService roleService;

    @GetMapping("/all")
    public List<RoleResponse> getAllRoles() {
        return roleService.getAll();
    }

    @GetMapping("/name/{roleName}")
    public RoleResponse getRoleByName(@PathVariable LibraryRoles roleName) {
        return roleService.getByName(roleName);
    }
}