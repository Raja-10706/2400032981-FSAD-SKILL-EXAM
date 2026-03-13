package com.klef.FsadExam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        // INSERT OPERATION
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Supplier s = new Supplier(
                "ABC Suppliers",
                "Electronics Parts",
                new Date(),
                "Active"
        );

        session.persist(s);   // insert record

        tx.commit();
        session.close();

        System.out.println("Supplier Inserted Successfully");


        // UPDATE OPERATION
        Session session2 = HibernateUtil.getSessionFactory().openSession();
        Transaction tx2 = session2.beginTransaction();

        Supplier sup = session2.get(Supplier.class, 1);

        if(sup != null)
        {
            sup.setName("XYZ Suppliers");
            sup.setStatus("Inactive");

            session2.merge(sup);   // update record

            System.out.println("Supplier Updated Successfully");
        }
        else
        {
            System.out.println("Supplier Not Found");
        }

        tx2.commit();
        session2.close();
    }
}