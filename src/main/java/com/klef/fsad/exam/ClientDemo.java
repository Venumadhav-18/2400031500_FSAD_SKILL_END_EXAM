package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {
        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        configuration.addAnnotatedClass(Supplier.class);

        try (SessionFactory sessionFactory = configuration.buildSessionFactory()) {
            try (Session session = sessionFactory.openSession()) {
                Transaction transaction = session.beginTransaction();
                try {
                    Supplier supplier = new Supplier(
                            "ABC Supplies",
                            "Office stationery and equipment",
                            new Date(),
                            "ACTIVE"
                    );

                    session.persist(supplier);
                    session.flush();

                    int supplierId = supplier.getId();
                    System.out.println("Inserted Supplier ID: " + supplierId);

                    Supplier fetched = session.get(Supplier.class, supplierId);
                    System.out.println("Fetched Supplier: " + fetched);

                    if (fetched != null) {
                        fetched.setName("ABC Global Supplies");
                        fetched.setStatus("UPDATED");
                        // No explicit update call required for a managed entity
                    }

                    transaction.commit();
                    System.out.println("Update committed successfully.");
                } catch (Exception e) {
                    if (transaction != null) {
                        transaction.rollback();
                    }
                    e.printStackTrace();
                }
            }
        }
    }
}
