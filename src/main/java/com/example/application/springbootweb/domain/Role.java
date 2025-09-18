package com.example.application.springbootweb.domain;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Role extends AbstractDomainClass {

    private String role;

    @ManyToMany(mappedBy = "roles")
    private List<WebUser> users = new ArrayList<>();

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public List<WebUser> getUsers() {
        return users;
    }

    public void setUsers(List<WebUser> users) {
        this.users = users;
    }

    public void addUser(WebUser user) {
        if (!this.users.contains(user)) {
            this.users.add(user);
        }

        if (!user.getRoles().contains(this)) {
            user.getRoles().add(this);
        }
    }

    public void removeUser(WebUser user) {
        this.users.remove(user);
        user.getRoles().remove(this);
    }
}





