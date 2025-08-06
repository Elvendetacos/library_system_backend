package com.testrocket.library_system_rocket.persistance.model;

import com.testrocket.library_system_rocket.persistance.model.enums.LibraryRoles;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class Role {
    private Long roleId;
    private LibraryRoles name;
}
