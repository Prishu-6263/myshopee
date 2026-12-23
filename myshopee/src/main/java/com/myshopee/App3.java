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

import com.myshopee.entity.Product;
import com.myshopee.entity.User;
import com.myshopee.service.ProductService;
import com.myshopee.util.HibernateUtil;

public class App3 
{
	//C:\Users\Admin\Desktop\images.jpeg
   

    public static void main( String[] args )
    {
  ProductService p =new ProductService();
  List<Product> list = p.getAllProduct();
  Iterator<Product> itr =list.iterator();
  while(itr.hasNext()) {
	  Product pr = itr.next();
	  System.out.println(pr.getName());
	  System.out.println(pr.getPrice());
	  System.out.println(pr.getQuantity());
	  System.out.println(pr.getStock());
	  
  }
    	
    	
    	
    }}

//    	System.out.println("enter 1.user operation 2.product operation ");
//    	switch(sc.nextInt()) {
//    	case 1:
//        	operationforUser();
//        	break;
//    	case 2:
//    	      operationforProduct();
//    	      break;
//
//    	}
//   
//    	
//    }
//    public static void operationforUser() {
//    	 boolean as= true;
//     	while(as) {
//     	System.out.println("select operation 1.adduser \n 2.list of user \n 3. update user \n 4. delete user \n 5.exit");
//     	switch(sc.nextInt()) {
//     	case 1 :
//     	    addUser();
//     	    break;
//     	case 2 :
//     	    UserList();
//     	    break;	
//     	    
//     	case 3 :
//     	    UpdateUser();
//         	    break;
//     	case 4 :
//     	    DeleteUser();
//         	    break;
//     	case 5:
//     		as =false;
//     		System.out.println("exit");
//     		break;
//     }
//     	}}
//        public static void operationforProduct() {
//        	 boolean prs= true;
//          	while(prs) {
//          	System.out.println("select operation 1.addProduct \n 2.ProductList \n 3. UpdateProduct \n 4. DeleteProduct \n 5.exit");
//          	switch(sc.nextInt()) {
//          	case 1 :
//          	    addProduct();
//          	    break;
//          	case 2 :
//          	    ProductList();
//          	    break;	
//          	    
//          	case 3 :
//          	    UpdateProduct();
//              	    break;
//          	case 4 :
//          	    DeleteProduct();
//              	    break;
//          	case 5:
//          		prs=false;
//          		System.out.println("exit");
//       
//          		break;
//
//          	}}}
//    
//    
//    
  
