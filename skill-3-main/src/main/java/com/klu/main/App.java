package com.klu.demo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.klu.entity.Product;
import com.klu.util.HibernateUtil;

public class HQLDemo {

    public static void main(String[] args) {

        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        try {

            // Task 3a
            sortProductsByPriceAscending(session);

            // Task 3b
            sortProductsByPriceDescending(session);

            // Task 3c
            filterProductsByCategory(session, "Electronics");

            // Task 3d
            searchProductsByName(session, "Laptop");

        } finally {

            session.close();
            factory.close();

        }
    }

    // Task 3a
    public static void sortProductsByPriceAscending(Session session) {

        List<Product> products =
                session.createQuery("FROM Product ORDER BY price ASC", Product.class).list();

        System.out.println("\nProducts sorted by price ASC:");

        for(Product p : products){
            System.out.println(p.getName() + " - " + p.getPrice());
        }
    }

    // Task 3b
    public static void sortProductsByPriceDescending(Session session) {

        List<Product> products =
                session.createQuery("FROM Product ORDER BY price DESC", Product.class).list();

        System.out.println("\nProducts sorted by price DESC:");

        for(Product p : products){
            System.out.println(p.getName() + " - " + p.getPrice());
        }
    }

    // Task 3c
    public static void filterProductsByCategory(Session session, String category) {

        List<Product> products =
                session.createQuery("FROM Product WHERE category = :cat", Product.class)
                .setParameter("cat", category)
                .list();

        System.out.println("\nProducts in category: " + category);

        for(Product p : products){
            System.out.println(p.getName() + " - " + p.getPrice());
        }
    }

    // Task 3d
    public static void searchProductsByName(Session session, String name) {

        List<Product> products =
                session.createQuery("FROM Product WHERE name = :name", Product.class)
                .setParameter("name", name)
                .list();

        System.out.println("\nSearch result for product: " + name);

        for(Product p : products){
            System.out.println(p.getName() + " - " + p.getPrice());
        }
    }
}