package com.javarush.main.dao;

import com.javarush.main.entity.movie.Language;
import org.hibernate.SessionFactory;

public class LanguageDAO extends MovieDAO<Language> {
    public LanguageDAO(SessionFactory sessionFactory) {
        super(Language.class, sessionFactory);
    }
}
