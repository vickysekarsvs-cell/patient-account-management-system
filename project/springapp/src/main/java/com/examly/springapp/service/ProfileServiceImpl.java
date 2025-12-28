package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
import com.examly.springapp.model.Profile;
import com.examly.springapp.repository.ProfileRepo;

@Service
public class ProfileServiceImpl implements ProfileService {

    @Autowired
    private ProfileRepo repo;

    public Profile save(Profile p) {
        return repo.save(p);
    }

    public List<Profile> getAll() {
        return repo.findAll();
    }

    public Profile get(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public Profile update(Long id, Profile p) {
        p.setId(id);
        return repo.save(p);
    }

    public List<Profile> byName(String n) {
        return repo.findByFirstName(n);
    }

    public List<Profile> search(String n, String a) {
        return repo.findByFirstNameAndAddress(n, a);
    }
}
