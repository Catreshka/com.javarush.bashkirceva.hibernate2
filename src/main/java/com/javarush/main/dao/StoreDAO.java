package com.javarush.main.dao;

import com.javarush.main.entity.movie.Store;
import org.hibernate.SessionFactory;

public class StoreDAO extends MovieDAO<Store> {
    public StoreDAO(SessionFactory sessionFactory) {
        super(Store.class, sessionFactory);
    }
}