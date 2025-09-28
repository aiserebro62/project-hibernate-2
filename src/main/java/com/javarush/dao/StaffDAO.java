package com.javarush.dao;

import com.javarush.dao.Generec.GenericDao;
import com.javarush.domein.Staff;
import org.hibernate.SessionFactory;

public class StaffDAO extends GenericDao<Staff> {
    public StaffDAO(SessionFactory sessionFactory) {
        super(Staff.class, sessionFactory);
    }
}
