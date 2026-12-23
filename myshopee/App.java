package com.myshopee;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import myOrganization.myApp.entity.Passport;
import myOrganization.myApp.entity.Person;

public class App 
{
    public static void main( String[] args )
    {
    	Configuration cfg =new Configuration();
    	cfg.configure("hibernate.cfg.xml");
    	cfg.addAnnotatedClass(User.class);
    	
    SessionFactory factory = cfg.buildSessionFactory();
    Session session = factory.openSession();
    Transaction transaction = session.beginTransaction();
    	
    }
}
