package com.inventory.dao;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;
public class ProductDAO {
    public void saveProduct(Product product) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(product);
        tx.commit();
        session.close();
    }
    public Product getProduct(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Product product = session.get(Product.class, id);
        session.close();
        return product;
    }
    public void updateProduct(int id, double price, int quantity) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        Product product = session.get(Product.class, id);
        product.setPrice(price);
        product.setQuantity(quantity);
        session.update(product);
        tx.commit();
        session.close();
    }
    public void deleteProduct(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
 Product product = session.get(Product.class, id);
        session.delete(product);
        tx.commit();
        session.close();
    }
    public void sortProductsByPriceAscending(Session session)
    {
        String hql = "FROM Product p ORDER BY p.price ASC";

        Query<Product> query = session.createQuery(hql, Product.class);
        List<Product> products = query.list();

        for(Product p : products)
        {
            System.out.println(p.getName() + " - " + p.getPrice());
        }
    }
    public void sortProductsByPriceDescending(Session session)
    {
        String hql = "FROM Product p ORDER BY p.price DESC";

        Query<Product> query = session.createQuery(hql, Product.class);
        List<Product> products = query.list();

        for(Product p : products)
        {
            System.out.println(p.getName() + " - " + p.getPrice());
        }
    }
}