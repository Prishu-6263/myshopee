package com.myshopee.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Order {
@Id
@GeneratedValue(strategy =GenerationType.AUTO)
private int id;
private String name;
private int quantity;
private double amount;

@ManyToOne
@JoinColumn(name ="user_id")
private User user;

@ManyToOne
@JoinColumn(name ="product_id")
private Product product;

public int getId() {
	return id;
}

public void setId(int id) {
	this.id = id;
}

public String getName() {
	return name;
}

public void setName(String name) {
	this.name = name;
}

public int getQuantity() {
	return quantity;
}

public void setQuantity(int quantity) {
	this.quantity = quantity;
}

public double getAmount() {
	return amount;
}

public void setAmount(double amount) {
	this.amount = amount;
}

public User getUser() {
	return user;
}

public void setUser(User user) {
	this.user = user;
}

public Product getProduct() {
	return product;
}

public void setProduct(Product product) {
	this.product = product;
}

public Order(int id, String name, int quantity, double amount, User user, Product product) {
	super();
	this.id = id;
	this.name = name;
	this.quantity = quantity;
	this.amount = amount;
	this.user = user;
	this.product = product;
}

public Order() {
	super();
	// TODO Auto-generated constructor stub
}

@Override
public String toString() {
	return "Order [id=" + id + ", name=" + name + ", quantity=" + quantity + ", amount=" + amount + ", user=" + user
			+ ", product=" + product + "]";
}


}
