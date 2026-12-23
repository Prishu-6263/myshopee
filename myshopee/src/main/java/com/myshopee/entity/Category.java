package com.myshopee.entity;

import java.util.List;

import jakarta.persistence.*;

@Entity
public class Category {
@Id
@GeneratedValue(strategy =GenerationType.AUTO)
private int id;
private String name;
private String description;
@OneToMany(mappedBy ="category", cascade = CascadeType.PERSIST)
private List<Product> product;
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
public String getDescription() {
	return description;
}
public void setDescription(String description) {
	this.description = description;
}
public List<Product> getProduct() {
	return product;
}
public void setProduct(List<Product> product) {
	this.product = product;
}
public Category(int id, String name, String description, List<Product> product) {
	super();
	this.id = id;
	this.name = name;
	this.description = description;
	this.product = product;
}
public Category() {
	super();
	// TODO Auto-generated constructor stub
}
@Override
public String toString() {
	return "Category [id=" + id + ", name=" + name + ", description=" + description + ", product=" + product + "]";
}


}
