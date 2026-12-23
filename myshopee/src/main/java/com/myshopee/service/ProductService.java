package com.myshopee.service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.myshopee.entity.Product;
import com.myshopee.entity.User;
import com.myshopee.util.HibernateUtil;

public class ProductService {
	  	
	 Scanner sc = new Scanner(System.in);
	  public  void  addProduct() {
	 	   SessionFactory factory =HibernateUtil.buildSessionFactory();
	 		Session session=factory.openSession();
	 		Transaction transaction = session.beginTransaction();
	 		
	 		Product pr =new Product();
	 		System.out.println("Enter name:");
	 		pr.setName(sc.next());
	 		System.out.println("Enter quantity:");
	 		pr.setQuantity(sc.nextInt());
	 		System.out.println("Enter stock:");
	 		pr.setStock(sc.nextInt());
	 		System.out.println("Enter price");
	 		pr.setPrice(sc.nextDouble());
	 		
	 		System.out.println("Enter imagepath");
	 		File file =new File(sc.next());
	 		byte[] image;
	 		try {
	 			image = Files.readAllBytes(file.toPath());
	 			pr.setImage(image);
	 		} catch (IOException e) {
	 			e.printStackTrace();
	 		}
	 		session.persist(pr);
	 		transaction.commit();
	 		System.out.println("product added successfully");
	 		session.close();
	 	    
	 }
	 public void SearchProductById() {
	 SessionFactory factory =HibernateUtil.buildSessionFactory();
	 	Session session =factory.openSession();
		Transaction transaction = session.beginTransaction();
		System.out.println("enter product id");
		Product pr =session.find(Product.class, sc.nextInt());
		System.out.println(pr.getName());
		System.out.println(pr.getPrice());
		System.out.println(pr.getQuantity());
		System.out.println(pr.getStock());
		transaction.commit();
		session.close();
		factory.close();
	 }
	 public List<Product> getAllProduct(){
		 SessionFactory factory =HibernateUtil.buildSessionFactory();
		 Session session =factory.openSession();
		 Query<Product> query =session.createQuery("FROM Product", Product.class);
		
		 return query.list();
		 
		 }
	 public  void  UpdateProduct() {
	 	 SessionFactory factory =HibernateUtil.buildSessionFactory();
	  Session session =factory.openSession();
		Transaction transaction = session.beginTransaction();
		System.out.println("Enter product id");
	    Product pr =session.find(Product.class, sc.nextInt());
		    System.out.println("Enter product name:");
			pr.setName(sc.next());
			System.out.println("Enter quantity:");
			pr.setQuantity(sc.nextInt());
			System.out.println("Enter stock:");
			pr.setStock(sc.nextInt());
			System.out.println("Enter price");
			pr.setPrice(sc.nextDouble());
			
			System.out.println("Enter imagepath");
			File file =new File(sc.next());
			byte[] image;
			try {
				image = Files.readAllBytes(file.toPath());
				pr.setImage(image);
			} catch (IOException e) {
				e.printStackTrace();
			}
			session.persist(pr);
			transaction.commit();
			System.out.println("product details updated");
			session.close();
	 
	 }
	 public  void DeleteProduct() {
	 	 SessionFactory factory =HibernateUtil.buildSessionFactory();
	  Session session =factory.openSession();
	  Transaction transaction = session.beginTransaction();
	  System.out.println("enter Product id");
		Product pr =session.find(Product.class, sc.nextInt());
		session.remove(pr);
		transaction.commit();
		System.out.println("product deleted");
		session.close();
	  
	 }
	 
	    
	    }

