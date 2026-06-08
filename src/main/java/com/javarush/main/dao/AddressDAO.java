package com.javarush.main.dao;

import com.javarush.main.entity.movie.Address;
import org.hibernate.SessionFactory;

public class AddressDAO extends MovieDAO<Address>{
    public AddressDAO(SessionFactory sessionFactory) {
        super(Address.class, sessionFactory);
    }
}
