package com.javarush.dao;

import com.javarush.dao.Generec.GenericDao;
import com.javarush.domein.Customer;
import org.hibernate.SessionFactory;

public class CustomerDAO extends GenericDao<Customer> {
    public CustomerDAO(SessionFactory sessionFactory) {
        super(Customer.class, sessionFactory);
    }
}
