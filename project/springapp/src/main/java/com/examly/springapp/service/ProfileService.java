package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Profile;

public interface ProfileService {
    Profile save(Profile p);
    List<Profile> getAll();
    Profile get(Long id);
    Profile update(Long id, Profile p);
    List<Profile> byName(String n);
    List<Profile> search(String n, String a);
}
