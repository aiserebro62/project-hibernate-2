package com.javarush.dao;

import com.javarush.dao.Generec.GenericDao;
import com.javarush.domein.Actor;
import org.hibernate.SessionFactory;


public class ActorDAO extends GenericDao<Actor> {

    public ActorDAO(SessionFactory sessionFactory) {
        super(Actor.class, sessionFactory);
    }
}
