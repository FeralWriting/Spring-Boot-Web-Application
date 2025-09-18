package com.example.application.springbootweb.services;

import com.example.application.springbootweb.domain.WebUser;
import com.example.application.springbootweb.repositories.UserRepository;
import com.example.application.springbootweb.services.security.EncryptionService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
//@Profile("springdatajpa")
public class UserServiceImpl implements UserService {

    private UserRepository userRepository;

    @Autowired
    public void setUserRepository(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    private EncryptionService encryptionService;

    @Autowired
    public void setEncryptionService(EncryptionService encryptionService) {
        this.encryptionService = encryptionService;
    }

    @Override
    public List<?> listAll() {
        List<WebUser> users = new ArrayList<>();
        userRepository.findAll().forEach(users::add);
        return users;
    }

    @Override
    public WebUser getById(Integer id) {
        return userRepository.findById(id).get();
    }

    @Override
    public WebUser saveOrUpdate(WebUser domainObject) {
        if (domainObject.getPassword() != null) {
            domainObject.setEncrytpedPassword(encryptionService.encryptString(domainObject.getPassword()));
        }

        return userRepository.save(domainObject);
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        userRepository.deleteById(id);
    }

    @Override
    public WebUser findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}










