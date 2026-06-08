package com.javarush.main.dao;

import com.javarush.main.entity.movie.Country;
import org.hibernate.SessionFactory;

public class CountryDAO extends MovieDAO<Country> {
    public CountryDAO(SessionFactory sessionFactory) {
        super(Country.class, sessionFactory);
    }
}
