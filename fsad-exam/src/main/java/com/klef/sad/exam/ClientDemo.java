package com.klef.sad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class ClientDemo {

    public static void main(String[] args) {

        // INSERT
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Vehicle v = new Vehicle("Car", "4 Wheeler", "Petrol", "Available");
        session.save(v);

        tx.commit();
        session.close();

        System.out.println("Inserted ID: " + v.getId());

        // UPDATE
        Session session2 = HibernateUtil.getSessionFactory().openSession();
        Transaction tx2 = session2.beginTransaction();

        Vehicle obj = session2.get(Vehicle.class, v.getId());

        if (obj != null) {
            obj.setName("Updated Car");
            obj.setStatus("Sold");
            session2.update(obj);
        }

        tx2.commit();
        session2.close();

        System.out.println("Updated Successfully");
    }
}