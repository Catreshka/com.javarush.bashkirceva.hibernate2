package com.javarush.main.dao;

import com.javarush.main.entity.movie.FilmText;
import org.hibernate.SessionFactory;

public class FilmTextDAO extends MovieDAO<FilmText> {
    public FilmTextDAO(SessionFactory sessionFactory) {
        super(FilmText.class, sessionFactory);
    }
}
