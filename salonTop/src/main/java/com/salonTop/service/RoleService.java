package com.salonTop.service;


import com.salonTop.entity.Role;

import java.util.List;

public interface RoleService {
    Role create(Role role);
    Role getById(Long id);
    List<Role> listAll();
    Role update(Long id, Role role);
    void delete(Long id);
}
