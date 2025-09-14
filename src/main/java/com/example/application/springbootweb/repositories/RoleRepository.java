package com.example.application.springbootweb.repositories;

import com.example.application.springbootweb.domain.Role;
import org.springframework.data.repository.CrudRepository;

public interface RoleRepository extends CrudRepository<Role, Integer> {
}
