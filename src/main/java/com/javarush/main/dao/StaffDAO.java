package com.javarush.main.dao;

import com.javarush.main.entity.movie.Staff;
import org.hibernate.SessionFactory;

public class StaffDAO extends MovieDAO<Staff> {
    public StaffDAO(SessionFactory sessionFactory) {

        super(Staff.class, sessionFactory);
    }


}
