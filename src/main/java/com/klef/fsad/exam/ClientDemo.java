package com.klef.fsad.exam;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
    public static void main(String[] args) throws Exception
    {
        Scanner sc = new Scanner(System.in);

        Configuration cfg = new Configuration();
        cfg.configure();

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        System.out.println("Enter Service Name:");
        String name = sc.nextLine();

        System.out.println("Enter Date (yyyy-MM-dd):");
        String d = sc.nextLine();

        Date date = new SimpleDateFormat("yyyy-MM-dd").parse(d);

        System.out.println("Enter Status:");
        String status = sc.nextLine();

        Service s = new Service(name,date,status);

        session.save(s);

        tx.commit();

        System.out.println("Record Inserted Successfully");

        // UPDATE NAME USING HQL
        session.beginTransaction();

        System.out.println("Enter ID to update Name:");
        int id1 = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter New Name:");
        String newname = sc.nextLine();

        Query q1 = session.createQuery("update Service set name=:n where id=:i");
        q1.setParameter("n", newname);
        q1.setParameter("i", id1);

        int result1 = q1.executeUpdate();

        session.getTransaction().commit();

        System.out.println("Name Updated : "+result1);

        // UPDATE STATUS USING HQL
        session.beginTransaction();

        System.out.println("Enter ID to update Status:");
        int id2 = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter New Status:");
        String newstatus = sc.nextLine();

        Query q2 = session.createQuery("update Service set status=:s where id=:i");
        q2.setParameter("s", newstatus);
        q2.setParameter("i", id2);

        int result2 = q2.executeUpdate();

        session.getTransaction().commit();

        System.out.println("Status Updated : "+result2);

        session.close();
        sf.close();
        sc.close();
    }
}