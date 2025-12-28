package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.UserAccount;

public interface UserAccountService {
    UserAccount save(UserAccount u);
    List<UserAccount> getAll();
    UserAccount get(Long id);
}
