package com.geetika.hibernate;

import org.hibernate.Session;

public class MainApp {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        // INSERT
        session.beginTransaction();

        Product p1 = new Product("Laptop","Gaming Laptop",80000,5);
        Product p2 = new Product("Mouse","Wireless Mouse",800,20);

        session.save(p1);
        session.save(p2);

        session.getTransaction().commit();

        System.out.println("Products inserted");

        // READ
        session.beginTransaction();

        Product p = session.get(Product.class,1);
        System.out.println("Product Name: " + p.getName());
        System.out.println("Price: " + p.getPrice());

        session.getTransaction().commit();

        // UPDATE
        session.beginTransaction();

        Product updateProduct = session.get(Product.class,1);
        updateProduct.setPrice(75000);

        session.update(updateProduct);

        session.getTransaction().commit();

        System.out.println("Product updated");

        // DELETE
        session.beginTransaction();

        Product deleteProduct = session.get(Product.class,2);
        session.delete(deleteProduct);

        session.getTransaction().commit();

        System.out.println("Product deleted");

        session.close();
    }
}