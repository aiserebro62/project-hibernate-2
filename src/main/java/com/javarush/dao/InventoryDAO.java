package com.javarush.dao;

import com.javarush.dao.Generec.GenericDao;
import com.javarush.domein.Inventory;
import org.hibernate.SessionFactory;

public class InventoryDAO extends GenericDao<Inventory> {
    public InventoryDAO(SessionFactory sessionFactory) {
        super(Inventory.class, sessionFactory);
    }
}
