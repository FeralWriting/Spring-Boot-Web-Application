package com.example.application.springbootweb.services;

import com.example.application.springbootweb.domain.WebUser;

public interface UserService extends CRUDService<WebUser> {

    WebUser findByUsername(String username);
}
