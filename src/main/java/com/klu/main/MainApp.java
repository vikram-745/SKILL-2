package com.klu.main;

import com.klu.entity.Product;
import com.klu.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class MainApp {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Product p = new Product("Tablet", "Electronics", 20000, 7);

        session.beginTransaction();
        session.save(p);
        session.getTransaction().commit();

        session.close();

        System.out.println("Product inserted successfully");
    }
}