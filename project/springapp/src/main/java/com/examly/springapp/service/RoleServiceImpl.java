package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import java.util.*;
import com.examly.springapp.model.Role;
import com.examly.springapp.repository.RoleRepo;

@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RoleRepo repo;

    public Role save(Role r) {
        return repo.save(r);
    }

    public List<Role> getAll() {
        return repo.findAll();
    }

    public Role get(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public Role update(Long id, Role r) {
        r.setId(id);
        return repo.save(r);
    }

    public Page<Role> page(int p, int s) {
        return repo.findAll(PageRequest.of(p, s, Sort.by("id")));
    }
}
