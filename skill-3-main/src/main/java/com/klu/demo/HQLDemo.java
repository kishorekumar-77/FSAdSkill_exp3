package com.klu.demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import com.klu.entity.Product;
import com.klu.util.HibernateUtil;

import java.util.List;

public class HQLDemo {

    public static void main(String[] args) {

        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        try {

            // Task 3a
            sortProductsByPriceAscending(session);

            // Task 3b
            sortProductsByPriceDescending(session);

        } finally {
            session.close();
            factory.close();
        }
    }

    // TASK 3a
    public static void sortProductsByPriceAscending(Session session) {

        Query<Product> query =
                session.createQuery("FROM Product ORDER BY price ASC", Product.class);

        List<Product> products = query.list();

        System.out.println("Products sorted by price ASC:");

        for(Product p : products){
            System.out.println(p.getName() + " - " + p.getPrice());
        }
    }

    // TASK 3b
    public static void sortProductsByPriceDescending(Session session) {

        Query<Product> query =
                session.createQuery("FROM Product ORDER BY price DESC", Product.class);

        List<Product> products = query.list();

        System.out.println("Products sorted by price DESC:");

        for(Product p : products){
            System.out.println(p.getName() + " - " + p.getPrice());
        }
    }
}