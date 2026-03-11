package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class ClientDemo {
    public static void main(String[] args) {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        // I. Insert records using persistent object
        Transaction tx = session.beginTransaction();
        
        Transport t1 = new Transport();
        t1.setName("Bus A");
        t1.setDate(new Date());
        t1.setStatus("Active");
        t1.setType("Bus");
        t1.setCapacity(50);
        
        Transport t2 = new Transport();
        t2.setName("Train X");
        t2.setDate(new Date());
        t2.setStatus("Inactive");
        t2.setType("Train");
        t2.setCapacity(200);
        
        session.persist(t1);
        session.persist(t2);
        
        tx.commit();

        // II. View all records using HQL with named parameters (no WHERE clause)
        Query<Transport> query = session.createQuery("from Transport t", Transport.class);
        List<Transport> transports = query.getResultList();

        System.out.println("All Transport Records:");
        for (Transport t : transports) {
            System.out.println(t.getId() + " | " + t.getName() + " | " + t.getStatus() + " | " + t.getType() + " | " + t.getCapacity());
        }

        session.close();
        factory.close();
    }
}
