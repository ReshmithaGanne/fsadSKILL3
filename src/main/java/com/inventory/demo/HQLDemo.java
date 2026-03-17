package com.inventory.demo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import com.inventory.entity.Product;
import com.inventory.loader.ProductDataLoader;
import com.inventory.util.HibernateUtil;

public class HQLDemo {

    public static void main(String[] args) {

        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        // Run only once to insert records
        //ProductDataLoader.loadSampleProducts(session);

        sortProductsByPriceAscending(session);
        sortProductsByPriceDescending(session);
        sortProductsByQuantityDescending(session);
        getFirstThreeProducts(session);
        countTotalProducts(session);
        filterProductsByPriceRange(session,20,100);

        session.close();
        factory.close();
    }

    // Sorting Ascending
    public static void sortProductsByPriceAscending(Session session){

        String hql="FROM Product p ORDER BY p.price ASC";

        Query<Product> query=session.createQuery(hql,Product.class);

        List<Product> products=query.list();

        System.out.println("Products sorted by price ASC");

        for(Product p:products)
            System.out.println(p);
    }

    // Sorting Descending
    public static void sortProductsByPriceDescending(Session session){

        String hql="FROM Product p ORDER BY p.price DESC";

        Query<Product> query=session.createQuery(hql,Product.class);

        List<Product> products=query.list();

        System.out.println("Products sorted by price DESC");

        for(Product p:products)
            System.out.println(p);
    }

    // Sort by Quantity
    public static void sortProductsByQuantityDescending(Session session){

        String hql="FROM Product p ORDER BY p.quantity DESC";

        Query<Product> query=session.createQuery(hql,Product.class);

        List<Product> products=query.list();

        System.out.println("Products sorted by quantity");

        for(Product p:products)
            System.out.println(p.getName()+" - "+p.getQuantity());
    }

    // Pagination
    public static void getFirstThreeProducts(Session session){

        Query<Product> query=session.createQuery("FROM Product",Product.class);

        query.setFirstResult(0);
        query.setMaxResults(3);

        List<Product> products=query.list();

        System.out.println("First 3 Products");

        for(Product p:products)
            System.out.println(p);
    }

    // Aggregate COUNT
    public static void countTotalProducts(Session session){

        Query<Long> query=session.createQuery(
                "SELECT COUNT(p) FROM Product p",Long.class);

        Long count=query.uniqueResult();

        System.out.println("Total Products: "+count);
    }

    // Price Range Filter
    public static void filterProductsByPriceRange(Session session,double min,double max){

        String hql="FROM Product p WHERE p.price BETWEEN :min AND :max";

        Query<Product> query=session.createQuery(hql,Product.class);

        query.setParameter("min",min);
        query.setParameter("max",max);

        List<Product> products=query.list();

        System.out.println("Products between "+min+" and "+max);

        for(Product p:products)
            System.out.println(p.getName()+" - "+p.getPrice());
    }
}