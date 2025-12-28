package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.UserRoleMapping;

public interface UserRoleMappingService {
    UserRoleMapping save(UserRoleMapping m);
    List<UserRoleMapping> getAll();
    UserRoleMapping get(Long id);
    UserRoleMapping update(Long id, UserRoleMapping m);
    List<UserRoleMapping> byUser(Long id);
    UserRoleMapping byUserRole(Long u, Long r);
}
