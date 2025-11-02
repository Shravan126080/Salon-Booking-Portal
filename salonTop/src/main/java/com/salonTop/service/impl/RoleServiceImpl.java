package com.salonTop.service.impl;


import com.salonTop.entity.Role;


import com.salonTop.entity.Role;
import com.salonTop.exception.NotFoundException;
import com.salonTop.repository.RoleRepository;
import com.salonTop.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    @Override
    public Role create(Role role) {
        return roleRepository.save(role);
    }

    @Override
    public Role getById(Long id) {
        return roleRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Role not found with id: " + id));
    }

    @Override
    public List<Role> listAll() {
        return roleRepository.findAll();
    }

    @Override
    public Role update(Long id, Role role) {
        Role existing = getById(id);
        existing.setName(role.getName());
        return roleRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        roleRepository.deleteById(id);
    }
}
