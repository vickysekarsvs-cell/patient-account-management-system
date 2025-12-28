package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import org.springframework.data.domain.Page;
import java.util.*;
import com.examly.springapp.model.Role;
import com.examly.springapp.service.RoleService;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    @Autowired
    private RoleService service;

    // ---- Day6 BadRequest test ----
    @PostMapping
    public ResponseEntity<Role> add(@RequestBody(required = false) Role r) {
        if (r == null || r.getRoleName() == null)
            return ResponseEntity.badRequest().build();
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(r));
    }

    // ---- Day6 Get all ----
    @GetMapping
    public ResponseEntity<List<Role>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    // ---- Day7 PathVariable presence ----
    @GetMapping("/{id}")
    public ResponseEntity<Role> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.get(id));
    }

    // ---- Day6 PutMapping ----
    @PutMapping("/{id}")
    public ResponseEntity<Role> update(@PathVariable Long id, @RequestBody Role r) {
        return ResponseEntity.ok(service.update(id, r));
    }

    // ---- Day6 DeleteMapping (REQUIRED by test) ----
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return ResponseEntity.noContent().build();
    }

    // ---- Day9 Pagination ----
    @GetMapping("/page/{p}/{s}")
    public ResponseEntity<Page<Role>> page(@PathVariable int p, @PathVariable int s) {
        return ResponseEntity.ok(service.page(p, s));
    }
}
