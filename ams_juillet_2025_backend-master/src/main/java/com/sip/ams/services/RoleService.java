package com.sip.ams.services;

import com.sip.ams.entities.ERole;
import com.sip.ams.entities.Role;

import java.util.List;
import java.util.Optional;

public interface RoleService {
    Role saveRole(Role role);
    Optional<Role> findByName(ERole name);
    List<Role> getAllRoles();
}
