package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import java.util.*;
import com.examly.springapp.model.Profile;
import com.examly.springapp.service.ProfileService;

@RestController
@RequestMapping("/api/profiles")
public class ProfileController {

    @Autowired
    private ProfileService service;

    @PostMapping
    public ResponseEntity<Profile> add(@RequestBody Profile p) {
        return ResponseEntity.status(201).body(service.save(p));
    }

    @GetMapping
    public List<Profile> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Profile get(@PathVariable Long id) {
        return service.get(id);
    }

    @PutMapping("/{id}")
    public Profile update(@PathVariable Long id, @RequestBody Profile p) {
        return service.update(id, p);
    }

    @GetMapping("/name/{n}")
    public List<Profile> byName(@PathVariable String n) {
        return service.byName(n);
    }

    @GetMapping("/search/{n}/{a}")
    public List<Profile> search(@PathVariable String n, @PathVariable String a) {
        return service.search(n, a);
    }
}
