package com.example.application.springbootweb.services.jpaservices;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.PersistenceUnit;

public abstract class AbstractJpaDaoService {

    protected EntityManagerFactory emf;

    @PersistenceUnit
    public void setEntityManagerFactory(EntityManagerFactory emf) {
        this.emf = emf;
    }
}
