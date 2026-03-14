package com.inventory.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.inventory.dao.ProductDAO;
import com.inventory.util.HibernateUtil;

public class App {

    public static void main(String[] args) {

        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        ProductDataLoader.loadSampleProducts(session);
        ProductDAO dao = new ProductDAO();

        dao.sortProductsByPriceAscending(session);
        dao.sortProductsByPriceDescending(session);

        session.close();
        factory.close();
    }
}