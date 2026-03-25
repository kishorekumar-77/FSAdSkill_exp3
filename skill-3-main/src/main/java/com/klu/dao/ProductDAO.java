package com.klu.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;
import com.klu.entity.Product;
import com.klu.util.HibernateUtil;

public class ProductDAO {

    public void getAllProducts(){

        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Product> products =
                session.createQuery("FROM Product",Product.class).list();

        for(Product p:products){
            System.out.println(p.getName()+" "+p.getPrice());
        }

        session.close();
    }
}