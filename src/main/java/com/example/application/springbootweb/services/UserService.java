package com.example.application.springbootweb.services;

import com.example.application.springbootweb.domain.User;

public interface UserService extends CRUDService<User> {

    User findByUsername(String username);
}
