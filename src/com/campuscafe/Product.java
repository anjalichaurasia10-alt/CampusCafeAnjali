package com.campuscafe;

public class Product {

	static int totalProducts = 0; // static variable: one copy shared by all products

	private String name; // instance variables: each product has its own
	private double price;
	private int quantity;

	// 1. No-argument constructor: sets default values
	Product() {
		this("Unknown", 0, 0); // calls the parameterized constructor
	}

	// 2. Parameterized constructor
	Product(String name, double price, int quantity) {
		this.name = name;
		this.price = price;
		this.quantity = quantity;
		totalProducts++;
	}

	// 3. Copy constructor
	Product(Product other) {
		// TODO: copy name, price and quantity from other into this object
		// TODO: remember to increase totalProducts too
		this(other.name,other.price,other.quantity);
	}

	public static int getTotalProducts() {
		return totalProducts;
	}

	public static void setTotalProducts(int totalProducts) {
		Product.totalProducts = totalProducts;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	// price * quantity (the int quantity is widened to double automatically)
	double stockValue() {
		// TODO: return the total value of this product's stock
		return price * quantity;
	}

	void display() {
		// TODO: print one line, for example: Samosa | Rs 15.0 | qty 20
		 System.out.println(name + " | Rs " + price + " | qty " + quantity);
	}
	
	public static void main(String[] args) {
		
		Product p1 = new Product("Tea", 10.5, 5);
		Product p2 = new Product(p1); // copy constructor
		p2.name = "Coffee"; 
		p1.display(); // Tea | Rs 10.5 | qty 5
		p2.display(); // Coffee | Rs 10.5 | qty 5
		//set p2.name = "Coffee". p1 must still be Tea, and Product.totalProducts must be 2.
		System.out.println("Total products: " + Product.totalProducts); // 2
	}

}
