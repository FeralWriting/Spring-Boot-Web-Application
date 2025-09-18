package com.example.application.springbootweb.services.mapservices;

import com.example.application.springbootweb.domain.DomainObject;
import com.example.application.springbootweb.domain.WebUser;
import com.example.application.springbootweb.services.UserService;
import com.example.application.springbootweb.services.security.EncryptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

@Service
@Profile("map")
public class UserServiceMapImpl extends AbstractMapService implements UserService {

    private EncryptionService encryptionService;

    @Autowired
    public void setEncryptionService(EncryptionService encryptionService) {
        this.encryptionService = encryptionService;
    }

    @Override
    public List<DomainObject> listAll() {
        return super.listAll();
    }

    @Override
    public WebUser getById(Integer id) {
        return (WebUser) super.getById(id);
    }

    @Override
    public WebUser saveOrUpdate(WebUser domainObject) {
        if (domainObject.getPassword() != null) {
            domainObject.setEncrytpedPassword(encryptionService.encryptString(domainObject.getPassword()));
        }

        return  (WebUser) super.saveOrUpdate(domainObject);
    }

    @Override
    public void delete(Integer id) {
        super.delete(id);
    }

    @Override
    public WebUser findByUsername(String userName) {
        Optional returnUser = domainMap.values().stream().filter(new Predicate<DomainObject>() {
            @Override
            public boolean test(DomainObject domainObject) {
                WebUser user = (WebUser) domainObject;

                return user.getUsername().equalsIgnoreCase(userName);
            }
        }).findFirst();

        return (WebUser) returnUser.get();
    }
}










