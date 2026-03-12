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
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // Insert Record
        CustomerAccount ca = new CustomerAccount(
                "Venush",
                "Customer Account Created",
                new Date(),
                "ACTIVE"
        );

        session.save(ca);

        tx.commit();
        System.out.println("Record Inserted");

        // Update Record
        Transaction tx2 = session.beginTransaction();

        CustomerAccount obj = session.get(CustomerAccount.class,1);
        obj.setName("Updated Name");
        obj.setStatus("INACTIVE");

        session.update(obj);

        tx2.commit();

        System.out.println("Record Updated");

        session.close();
        sf.close();
    }
}