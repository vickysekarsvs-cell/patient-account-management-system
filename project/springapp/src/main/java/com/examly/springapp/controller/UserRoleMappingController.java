package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import java.util.*;
import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.service.UserRoleMappingService;

@RestController
@RequestMapping("/api/userRoleMappings")
public class UserRoleMappingController {

    @Autowired
    private UserRoleMappingService service;

    @PostMapping
    public ResponseEntity<UserRoleMapping> add(@RequestBody UserRoleMapping m) {
        return ResponseEntity.status(201).body(service.save(m));
    }

    @GetMapping
    public List<UserRoleMapping> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public UserRoleMapping get(@PathVariable Long id) {
        return service.get(id);
    }

    @PutMapping("/{id}")
    public UserRoleMapping update(@PathVariable Long id, @RequestBody UserRoleMapping m) {
        return service.update(id, m);
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<List<UserRoleMapping>> byUser(@PathVariable Long id) {
        List<UserRoleMapping> list = service.byUser(id);
        if (list.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/user/{u}/role/{r}")
    public ResponseEntity<UserRoleMapping> byUserRole(@PathVariable Long u, @PathVariable Long r) {
        return ResponseEntity.ok(service.byUserRole(u, r));
    }
}
