package com.javarush.main.dao;

import com.javarush.main.entity.movie.Inventory;
import org.hibernate.SessionFactory;

public class InventoryDAO extends MovieDAO<Inventory> {
    public InventoryDAO(SessionFactory sessionFactory) {
        super(Inventory.class, sessionFactory);
    }
}
