package com.javarush.main.dao;

import com.javarush.main.entity.movie.Actor;
import org.hibernate.SessionFactory;

public class ActorDAO extends MovieDAO<Actor>{

    public ActorDAO(SessionFactory sessionFactory) {
        super(Actor.class,sessionFactory);
    }
}
