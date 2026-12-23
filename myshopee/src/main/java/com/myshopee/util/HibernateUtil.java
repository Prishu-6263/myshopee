package com.myshopee.util;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.myshopee.entity.Category;
import com.myshopee.entity.Product;
import com.myshopee.entity.User;

public class HibernateUtil {
	private static SessionFactory factory;
 
public static SessionFactory buildSessionFactory() {
	Configuration cfg =new Configuration();
	cfg.configure("hibernate.cfg.xml");
	cfg.addAnnotatedClass(Category.class);
	cfg.addAnnotatedClass(Product.class);
	factory =cfg.buildSessionFactory();
	System.out.println("database connected successfully");
	
	return factory;
	
}
}
