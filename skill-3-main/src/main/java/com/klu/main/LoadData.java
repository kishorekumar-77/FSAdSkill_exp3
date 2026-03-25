package com.klu.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.klu.util.HibernateUtil;
import com.klu.loader.ProductDataLoader;

public class LoadData {

    public static void main(String[] args) {

        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        ProductDataLoader.loadSampleProducts(session);

        session.close();
        factory.close();
    }
}