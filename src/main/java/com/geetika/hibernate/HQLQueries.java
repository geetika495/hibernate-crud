package com.geetika.hibernate;

import org.hibernate.Session;
import org.hibernate.query.Query;
import java.util.List;

public class HQLQueries {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        // Add additional products
        session.beginTransaction();

        session.save(new Product("Keyboard","Electronics",1200,15));
        session.save(new Product("Monitor","Electronics",12000,7));
        session.save(new Product("Printer","Electronics",9000,4));
        session.save(new Product("Speaker","Electronics",3000,10));
        session.save(new Product("Tablet","Electronics",25000,3));
        session.save(new Product("Headphones","Electronics",1500,12));

        session.getTransaction().commit();

        System.out.println("Additional Products Inserted");


        // 1. Sort by price ASC
        Query<Product> q1 = session.createQuery("FROM Product ORDER BY price ASC", Product.class);
        List<Product> list1 = q1.list();

        System.out.println("\nProducts sorted by price (ASC)");
        list1.forEach(p -> System.out.println(p.getName()+" "+p.getPrice()));


        session.close();
    }
}