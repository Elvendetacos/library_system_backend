package com.testrocket.library_system_rocket.web.dto.response;

import com.testrocket.library_system_rocket.persistance.model.enums.LibraryRoles;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Date;

@Builder
@Getter @Setter
public class RoleResponse {
    private Long roleId;
    private LibraryRoles name;
}
