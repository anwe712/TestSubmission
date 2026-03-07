package com.app.dao.impl;

import javax.persistence.EntityManager;

import com.app.dao.OrderDAO;
import com.app.entity.Order;
import com.app.util.JPAUtil;

public class OrderDAOImpl implements OrderDAO {

    EntityManager em = JPAUtil.getEntityManager();

    @Override
    public String saveOrder(Order order) {

        em.getTransaction().begin();
        em.persist(order);
        em.getTransaction().commit();

        return "Order Saved";
    }

    @Override
    public String updateOrder(Order order) {

        em.getTransaction().begin();
        em.merge(order);
        em.getTransaction().commit();

        return "Order Updated";
    }

    @Override
    public String deleteOrderById(int id) {

        Order order = em.find(Order.class, id);

        if(order != null) {
            em.getTransaction().begin();
            em.remove(order);
            em.getTransaction().commit();
            return "Order Deleted";
        }

        return "Order Not Found";
    }

    @Override
    public Order getOrderById(int id) {
        return em.find(Order.class, id);
    }
}