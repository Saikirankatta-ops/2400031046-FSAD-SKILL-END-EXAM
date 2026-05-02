package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();

        
        Transaction tx = session.beginTransaction();

        Hospital h = new Hospital(
                "Apollo Hospital",
                "Multi-speciality hospital",
                new Date(),
                "Active"
        );

        session.save(h);
        tx.commit();

        System.out.println("Inserted ID: " + h.getId());

       
        Hospital fetched = session.get(Hospital.class, h.getId());

        System.out.println("\nFetched Record:");
        System.out.println("ID: " + fetched.getId());
        System.out.println("Name: " + fetched.getName());
        System.out.println("Description: " + fetched.getDescription());
        System.out.println("Date: " + fetched.getDate());
        System.out.println("Status: " + fetched.getStatus());

        session.close();
        factory.close();
    }
}