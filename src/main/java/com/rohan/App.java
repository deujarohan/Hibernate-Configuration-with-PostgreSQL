package com.rohan;

import org.hibernate.cfg.Configuration;
import org.hibernate.Transaction;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class App 
{
    public static void main( String[] args )
    {
       Car c1 = new Car();
        c1.setcId(101);
        c1.setcName("Ford Mustang");
        c1.setcMilage(7);

        Car c2 = new Car();
        c2.setcId(105);
        c2.setcName("Ferari");
        c2.setcMilage(3);
        
        //hibernate save my c1 object

        //Db creation complete
        Configuration config = new Configuration();
        config.addAnnotatedClass(com.rohan.Car.class);
        config.configure(Thread.currentThread()
        .getContextClassLoader()
        .getResource("hibernate.cfg.xml"));

        SessionFactory sf = config.buildSessionFactory();

        //same thing in short
        // SessionFactory sf = new Configuration()
        //                     .addAnnotatedClass(com.rohan.Car.class)
        //                     .configure("hibernate.cfg.xml")
        //                     .buildSessionFactory();

        Session session = sf.openSession();

        //Transaction is needed while saving/ updating/ deleting
        Transaction transaction = session.beginTransaction();

        session.persist(c1); // to save object
        session.merge(c2);// to update existing object

        //to remove
        // Car r1 = session.find(Car.class, 105);// searching for the car
        // session.remove(r1); // to remove object with the help of id



        //for auto save of object
        transaction.commit();

        //close session and session factory
        session.close();
        sf.close();
    }
}
