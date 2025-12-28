package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.repository.UserRoleMappingRepo;

@Service
public class UserRoleMappingServiceImpl implements UserRoleMappingService {

    @Autowired
    private UserRoleMappingRepo repo;

    public UserRoleMapping save(UserRoleMapping m) {
        return repo.save(m);
    }

    public List<UserRoleMapping> getAll() {
        return repo.findAll();
    }

    public UserRoleMapping get(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public UserRoleMapping update(Long id, UserRoleMapping m) {
        m.setId(id);
        return repo.save(m);
    }

    public List<UserRoleMapping> byUser(Long id) {
        return repo.findByUserId(id);
    }

    public UserRoleMapping byUserRole(Long u, Long r) {
        return repo.findByUserIdAndRoleId(u, r).orElseThrow();
    }
}
