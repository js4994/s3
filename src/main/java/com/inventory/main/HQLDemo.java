package com.inventory.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

public class HQLDemo {

    public static void main(String[] args) {

        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        countProductsInStock(session);
        countProductsByDescription(session);
        findMinMaxPrice(session);
        findProductsBetweenPrice(session, 1000, 5000);
        findProductsStartingWith(session, "L");
        findProductsEndingWith(session, "e");
        findProductsContaining(session, "a");

        session.close();
        factory.close();
    }

    // Count products with quantity > 0
    public static void countProductsInStock(Session session) {

        String hql = "SELECT COUNT(p) FROM Product p WHERE p.quantity > 0";

        Query<Long> query = session.createQuery(hql, Long.class);

        Long count = query.uniqueResult();

        System.out.println("\nProducts In Stock = " + count);
    }

    // Group by description
    public static void countProductsByDescription(Session session) {

        String hql = "SELECT p.description, COUNT(p) FROM Product p GROUP BY p.description";

        Query<Object[]> query = session.createQuery(hql, Object[].class);

        List<Object[]> list = query.list();

        System.out.println("\nProducts by Category");

        for (Object[] row : list) {
            String desc = (String) row[0];
            Long count = (Long) row[1];

            System.out.println(desc + " : " + count);
        }
    }

    // Min and Max price
    public static void findMinMaxPrice(Session session) {

        String hql = "SELECT MIN(p.price), MAX(p.price) FROM Product p";

        Query<Object[]> query = session.createQuery(hql, Object[].class);

        Object[] result = query.uniqueResult();

        Double min = (Double) result[0];
        Double max = (Double) result[1];

        System.out.println("\nMinimum Price = " + min);
        System.out.println("Maximum Price = " + max);
    }

    // Price range filter
    public static void findProductsBetweenPrice(Session session, double min, double max) {

        String hql = "FROM Product p WHERE p.price BETWEEN :min AND :max";

        Query<Product> query = session.createQuery(hql, Product.class);

        query.setParameter("min", min);
        query.setParameter("max", max);

        List<Product> list = query.list();

        System.out.println("\nProducts between " + min + " and " + max);

        for (Product p : list) {
            System.out.println(p.getName() + " - " + p.getPrice());
        }
    }

    // Names starting with
    public static void findProductsStartingWith(Session session, String prefix) {

        String hql = "FROM Product p WHERE p.name LIKE :pattern";

        Query<Product> query = session.createQuery(hql, Product.class);

        query.setParameter("pattern", prefix + "%");

        List<Product> list = query.list();

        System.out.println("\nProducts starting with " + prefix);

        for (Product p : list) {
            System.out.println(p.getName());
        }
    }

    // Names ending with
    public static void findProductsEndingWith(Session session, String suffix) {

        String hql = "FROM Product p WHERE p.name LIKE :pattern";

        Query<Product> query = session.createQuery(hql, Product.class);

        query.setParameter("pattern", "%" + suffix);

        List<Product> list = query.list();

        System.out.println("\nProducts ending with " + suffix);

        for (Product p : list) {
            System.out.println(p.getName());
        }
    }

    // Names containing
    public static void findProductsContaining(Session session, String text) {

        String hql = "FROM Product p WHERE p.name LIKE :pattern";

        Query<Product> query = session.createQuery(hql, Product.class);

        query.setParameter("pattern", "%" + text + "%");

        List<Product> list = query.list();

        System.out.println("\nProducts containing " + text);

        for (Product p : list) {
            System.out.println(p.getName());
        }
    }
}