package com.javarush.dao;

import com.javarush.dao.Generec.GenericDao;
import com.javarush.domein.Category;
import org.hibernate.SessionFactory;

public class CategoryDAO extends GenericDao<Category> {
    public CategoryDAO(SessionFactory sessionFactory) {
        super(Category.class, sessionFactory);
    }
}
