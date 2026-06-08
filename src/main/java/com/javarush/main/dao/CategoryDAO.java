package com.javarush.main.dao;

import com.javarush.main.entity.movie.Category;
import org.hibernate.SessionFactory;

public class CategoryDAO extends MovieDAO<Category> {
    public CategoryDAO(SessionFactory sessionFactory) {
        super(Category.class, sessionFactory);
    }
}
