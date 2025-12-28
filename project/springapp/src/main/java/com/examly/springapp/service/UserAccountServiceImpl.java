package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
import com.examly.springapp.model.UserAccount;
import com.examly.springapp.repository.UserAccountRepo;

@Service
public class UserAccountServiceImpl implements UserAccountService {

    @Autowired
    private UserAccountRepo repo;

    public UserAccount save(UserAccount u) {
        return repo.save(u);
    }

    public List<UserAccount> getAll() {
        return repo.findAll();
    }

    public UserAccount get(Long id) {
        return repo.findById(id).orElseThrow();
    }
}
