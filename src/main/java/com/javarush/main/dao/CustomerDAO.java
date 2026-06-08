package com.javarush.main.dao;

import com.javarush.main.entity.movie.Customer;
import org.hibernate.SessionFactory;

public class CustomerDAO extends MovieDAO<Customer> {
    public CustomerDAO(SessionFactory sessionFactory) {
        super(Customer.class, sessionFactory);
    }
}
