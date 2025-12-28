package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.*;
import com.examly.springapp.model.Profile;

@Repository
public interface ProfileRepo extends JpaRepository<Profile,Long>{
    List<Profile> findByFirstName(String name);
    List<Profile> findByFirstNameAndAddress(String n,String a);
}
