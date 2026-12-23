package com.myshopee.service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.myshopee.entity.User;
import com.myshopee.util.HibernateUtil;

public class UserService {
	 Scanner sc = new Scanner(System.in);
	public  void  addUser() {
 	   SessionFactory factory =HibernateUtil.buildSessionFactory();
 		Session session=factory.openSession();
 		Transaction transaction = session.beginTransaction();
 		
 		User us =new User();
 		System.out.println("Enter name:");
 		us.setName(sc.next());
 		System.out.println("Enter email:");
 		us.setEmail(sc.next());
 		System.out.println("Enter password:");
 		us.setPassword(sc.next());
 		System.out.println("Image path");
 		File file =new File(sc.next());
 		byte[] image;
 		try {
 			image = Files.readAllBytes(file.toPath());
 			us.setProfilePic(image);
 		} catch (IOException e) {
 			e.printStackTrace();
 		}
 		session.persist(us);
 		transaction.commit();
 		session.close();
 	    
 }
 public  void SearchUserById() {
 SessionFactory factory =HibernateUtil.buildSessionFactory();
 	Session session =factory.openSession();
	Transaction transaction = session.beginTransaction();
	System.out.println("enter user id");
	User user =session.find(User.class, sc.nextInt());
	System.out.println(user.getName());
	System.out.println(user.getEmail());
	System.out.println(user.getPassword());
	System.out.println(user.getProfilePic());
	transaction.commit();
	session.close();
	factory.close();
 }
 public List<User> getALlUsers(){
 SessionFactory factory =HibernateUtil.buildSessionFactory();
 Session session =factory.openSession();
 Query<User> query =session.createQuery("FROM User", User.class);

 return query.list();
 
 }
 public  void  UpdateUser() {
 	 SessionFactory factory =HibernateUtil.buildSessionFactory();
  Session session =factory.openSession();
	Transaction transaction = session.beginTransaction();
	System.out.println("enter user id");
	User user =session.find(User.class, sc.nextInt());
	System.out.println("Enter name:");
	user.setName(sc.next());
	System.out.println("Enter email:");
	user.setEmail(sc.next());
	System.out.println("Enter password:");
	user.setPassword(sc.next());
	System.out.println("Image path");
	File file =new File(sc.next());
	byte[] image;
	try {
		image = Files.readAllBytes(file.toPath());
		user.setProfilePic(image);
	} catch (IOException e) {
		e.printStackTrace();
	}
	session.persist(user);
	transaction.commit();
	session.close();
 
 }
 public  void DeleteUser() {
 	 SessionFactory factory =HibernateUtil.buildSessionFactory();
  Session session =factory.openSession();
  Transaction transaction = session.beginTransaction();
  System.out.println("enter user id");
	User user =session.find(User.class, sc.nextInt());
	session.remove(user);
	transaction.commit();
	System.out.println("user deleted");
	session.close();
  
 }
}
