package com.example.demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.example.loader.ProductDataLoader;
import com.example.util.HibernateUtil;

public class HQLDemo {

public static void main(String[] args) {

SessionFactory factory=HibernateUtil.getSessionFactory();
Session session=factory.openSession();

ProductDataLoader.loadProducts(session);

session.close();
factory.close();

}
}