package com.javarush.dao;

import com.javarush.dao.Generec.GenericDao;
import com.javarush.domein.FilmText;
import org.hibernate.SessionFactory;

public class FilmTextDAO extends GenericDao<FilmText> {
    public FilmTextDAO(SessionFactory sessionFactory) {
        super(FilmText.class, sessionFactory);
    }
}
