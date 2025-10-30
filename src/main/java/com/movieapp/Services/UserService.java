package com.movieapp.services;

import com.movieapp.model.Customer;
import com.movieapp.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class UserService {
    public void register(Customer customer) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.persist(customer);
        tx.commit();
        session.close();
    }

    public Customer login(String username, String password) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Customer> query = session.createQuery("FROM Customer WHERE username = :username AND password = :password", Customer.class);
        query.setParameter("username", username);
        query.setParameter("password", password);
        Customer customer = query.uniqueResult();
        session.close();
        return customer;
    }

    public Customer getCustomerByUsername(String username) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Customer> query = session.createQuery("FROM Customer WHERE username = :username", Customer.class);
        query.setParameter("username", username);
        Customer customer = query.uniqueResult();
        session.close();
        return customer;
    }
}