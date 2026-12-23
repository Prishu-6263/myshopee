package com.myshopee.entity;

import java.util.Arrays;
import java.util.List;

import jakarta.persistence.*;
@Entity
public class Product {
@Id
@GeneratedValue(strategy =GenerationType.AUTO)
private int id;
private String name;
private int quantity;
private int stock;
private double price;
@Lob
@Column (name ="Image",columnDefinition="MEDIUMBLOB")
private byte[] image;

@ManyToOne
@JoinColumn(name ="category_id")
private Category category;

@OneToMany(mappedBy ="product")
private List<Order> order;


public List<Order> getOrder() {
	return order;
}

public void setOrder(List<Order> order) {
	this.order = order;
}

public Category getCategory() {
	return category;
}

public void setCategory(Category category) {
	this.category = category;
}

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

public int getStock() {
	return stock;
}

public void setStock(int stock) {
	this.stock = stock;
}

public double getPrice() {
	return price;
}

public void setPrice(double price) {
	this.price = price;
}

public byte[] getImage() {
	return image;
}

public void setImage(byte[] image) {
	this.image = image;
}

public Product(int id, String name, int quantity, int stock, double price, byte[] image) {
	super();
	this.id = id;
	this.name = name;
	this.quantity = quantity;
	this.stock = stock;
	this.price = price;
	this.image = image;
}

public Product(int id, String name, int quantity, int stock, double price, byte[] image, Category category,
		List<Order> order) {
	super();
	this.id = id;
	this.name = name;
	this.quantity = quantity;
	this.stock = stock;
	this.price = price;
	this.image = image;
	this.category = category;
	this.order = order;
}

public Product() {
	super();
	// TODO Auto-generated constructor stub
}

@Override
public String toString() {
	return "Product [id=" + id + ", name=" + name + ", quantity=" + quantity + ", stock=" + stock + ", price=" + price
			+ ", image=" + Arrays.toString(image) + ", category=" + category + ", order=" + order + "]";
}








}
