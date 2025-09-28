package com.javarush.dao;

import com.javarush.dao.Generec.GenericDao;
import com.javarush.domein.Address;
import org.hibernate.SessionFactory;

public class AddressDAO extends GenericDao<Address> {
    public AddressDAO(SessionFactory sessionFactory) {
        super(Address.class, sessionFactory);
    }
}
