package com.example.application.springbootweb.repositories;

import com.example.application.springbootweb.domain.WebUser;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<WebUser, Integer> {
    WebUser findByUsername(String username);
}
