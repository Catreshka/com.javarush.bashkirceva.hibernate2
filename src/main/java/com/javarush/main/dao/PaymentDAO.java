package com.javarush.main.dao;

import com.javarush.main.entity.movie.Payment;
import org.hibernate.SessionFactory;

public class PaymentDAO extends MovieDAO<Payment> {
    public PaymentDAO(SessionFactory sessionFactory) {
        super(Payment.class, sessionFactory);
    }
}