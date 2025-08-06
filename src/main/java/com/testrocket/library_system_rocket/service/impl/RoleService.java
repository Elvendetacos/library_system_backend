package com.testrocket.library_system_rocket.service.impl;

import com.testrocket.library_system_rocket.persistance.model.Role;
import com.testrocket.library_system_rocket.persistance.model.enums.LibraryRoles;
import com.testrocket.library_system_rocket.persistance.repository.IRoleRepository;
import com.testrocket.library_system_rocket.service.IRoleService;
import com.testrocket.library_system_rocket.web.dto.response.RoleResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RoleService implements IRoleService {
    @Autowired
    private IRoleRepository roleRepository;

    @Override
    public List<RoleResponse> getAll() {
        List<Role> roles = roleRepository.findAll();
        return roles.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public RoleResponse getByName(LibraryRoles name) {
        Role role = roleRepository.findByName(name);
        return role != null ? toResponse(role) : null;
    }

    private RoleResponse toResponse(Role role) {
        return RoleResponse.builder()
                .roleId(role.getRoleId())
                .name(role.getName())
                .build();
    }

    private Role toRole(RoleResponse roleResponse) {
        Role role = new Role();
        role.setRoleId(roleResponse.getRoleId());
        role.setName(roleResponse.getName());
        return role;
    }
}
