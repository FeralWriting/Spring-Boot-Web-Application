package com.example.application.springbootweb.services.jpaservices;

import com.example.application.springbootweb.domain.WebUser;
import com.example.application.springbootweb.services.UserService;
import com.example.application.springbootweb.services.security.EncryptionService;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Profile("jpadao")
public class UserServiceJpaDaoImpl extends AbstractJpaDaoService implements UserService {

    private EncryptionService encryptionService;

    @Autowired
    public void setEncryptionService(EncryptionService encryptionService) {
        this.encryptionService = encryptionService;
    }

    @Override
    public List<?> listAll() {
        EntityManager em = emf.createEntityManager();

        return em.createQuery("from \"WebUser\"", WebUser.class).getResultList();
    }

    @Override
    public WebUser getById(Integer id) {
        EntityManager em = emf.createEntityManager();

        return em.find(WebUser.class, id);
    }

    @Override
    public WebUser saveOrUpdate(WebUser domainObject) {
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();

        if (domainObject.getPassword() != null) {
            domainObject.setEncrytpedPassword(encryptionService.encryptString(domainObject.getPassword()));
        }

        WebUser savedUser = em.merge(domainObject);
        em.getTransaction().commit();

        return savedUser;
    }

    @Override
    public void delete(Integer id) {
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();
        em.remove(em.find(WebUser.class, id));
        em.getTransaction().commit();
    }

    @Override
    public WebUser findByUsername(String username) {
        EntityManager em = emf.createEntityManager();

        return em.createQuery("from \"WebUser\" where username = :username", WebUser.class).setParameter("username", username).getSingleResult();
    }
}










