package com.examly.springapp.service;

import java.util.List;
import org.springframework.data.domain.Page;
import com.examly.springapp.model.Role;

public interface RoleService {
    Role save(Role r);
    List<Role> getAll();
    Role get(Long id);
    Role update(Long id, Role r);
    Page<Role> page(int p, int s);
}
