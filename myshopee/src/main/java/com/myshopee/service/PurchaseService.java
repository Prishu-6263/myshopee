package com.myshopee.service;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.myshopee.entity.Order;
import com.myshopee.entity.Product;
import com.myshopee.entity.User;
import com.myshopee.util.HibernateUtil;

public class PurchaseService {
 Scanner sc = new Scanner(System.in);
 public void purchaseProduct() {
     SessionFactory factory = HibernateUtil.buildSessionFactory();
     Session session = factory.openSession();
     Transaction transaction = session.beginTransaction();
     System.out.println("Enter User ID:");
	 int userid = sc.nextInt();
     System.out.println("Enter Product ID:");
	 int productid = sc.nextInt();
     System.out.println("Enter Quantity:");
	 int qty = sc.nextInt();

	 User user = session.find(User.class, userid);
	 Product product = session.find(Product.class, productid);

	 Order order = new Order();
	 order.setUser(user);
	 order.setProduct(product);
	 order.setQuantity(qty);
	 order.setAmount(product.getPrice() * qty);

	 session.persist(order);
	 transaction.commit();

	System.out.println("Order placed successfully!");

	session.close();
	factory.close();
	    }
	
}
