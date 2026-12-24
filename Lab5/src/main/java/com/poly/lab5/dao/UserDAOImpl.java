package com.poly.lab5.dao;

import com.poly.lab5.entity.User;
import com.poly.lab5.util.JpaUtil;

import javax.persistence.EntityManager;

public class UserDAOImpl implements UserDAO {
    @Override
    public User findById(String id) {
        if (id == null || id.trim().isEmpty()) {
            return null;
        }
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.find(User.class, id.trim());
        } finally {
            em.close();
        }
    }
}
