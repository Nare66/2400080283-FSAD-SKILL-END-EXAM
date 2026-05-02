package com.klu.main;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.klu.main.HibernateUtil;   // ✅ FIXED
import com.klu.entity.Movie;

import java.util.Date;

public class MovieApp {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        // I. Insert using persist()
        Transaction tx1 = session.beginTransaction();

        Movie m = new Movie("Inception", new Date(), "Released");
        session.persist(m);

        tx1.commit();

        // II. HQL Update with positional parameters
        Transaction tx2 = session.beginTransaction();

        String hql = "update Movie set name = ?1, status = ?2 where id = ?3";
        Query<?> query = session.createQuery(hql);

        query.setParameter(1, "Interstellar");
        query.setParameter(2, "Updated");
        query.setParameter(3, m.getId()); // ✅ dynamic ID

        int result = query.executeUpdate();

        tx2.commit();
        session.close();

        System.out.println("Rows updated: " + result);
    }
}