package com.myshopee;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.myshopee.entity.Category;
import com.myshopee.entity.Product;
import com.myshopee.entity.User;
import com.myshopee.service.ProductService;
import com.myshopee.util.HibernateUtil;

public class App 
{
	//C:\Users\Admin\Desktop\images.jpeg
   

    public static void main( String[] args )
    {
  
    }
    public void getuserlist() {
    	ProductService p =new ProductService();
    	  List<Product> list = p.getAllProduct();
    	  Iterator<Product> itr =list.iterator();
    	  while(itr.hasNext()) {
    		  Product pr = itr.next();
    		  System.out.println(pr.getName());
    		  System.out.println(pr.getPrice());
    		  System.out.println(pr.getQuantity());
    		  System.out.println(pr.getStock());
    	  }}
    public void mapping() {
 	SessionFactory factory = HibernateUtil.buildSessionFactory();
	Session session = factory.openSession();
	Transaction transaction = session.beginTransaction();
Category ct =new Category();
ct.setName("electronic");
ct.setDescription("electronic items");

Product pr =session.find(Product.class, 1);
Product pr1=session.find(Product.class, 2);
pr.setCategory(ct);
pr1.setCategory(ct);

List <Product> prl =new ArrayList<Product>();
prl.add(pr);
prl.add(pr1);
ct.setProduct(prl);

session.persist(ct);
transaction.commit();
session.close();
}
}