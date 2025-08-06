package com.testrocket.library_system_rocket.web.dto.request;

import com.testrocket.library_system_rocket.persistance.model.enums.LibraryRoles;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter @Setter
public class RoleRequest {
    private LibraryRoles name;
}
