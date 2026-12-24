package com.campuscafe;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in); // reading input: provided for you
		Product[] products = new Product[10]; // an array with room for 10 products
		int count = 0; // how many products are stored so far
		int choice;
		do {
			System.out.println("\n--- Campus Cafe Inventory ---");
			System.out.println("1. Add product");
			System.out.println("2. Display all products");
			System.out.println("3. Total stock value");
			System.out.println("4. Average price");
			System.out.println("5. Restock a product");
			System.out.println("6. Duplicate a product");
			System.out.println("0. Exit");
			System.out.print("Choose: ");
			choice = sc.nextInt();
			sc.nextLine(); // clears the leftover newline after nextInt()
			if (choice < 0 || choice > 6) {
				System.out.println("Invalid choice, try again.");
			}
			switch (choice) {
			case 1:
				System.out.print("Name: ");
				String name = sc.nextLine();
				System.out.print("Price: ");
				double price = sc.nextDouble();
				System.out.print("Quantity: ");
				int quantity = sc.nextInt();
				sc.nextLine();
				// TODO: if the array is full (count is 10), print a message
				if (count >= 10) {
					System.out.println("Product array is full!");
					break;
				} else if (price <= 0 || quantity < 0) {
					// TODO: else if price <= 0 or quantity < 0, print an error message
					System.out.println("Error: Price must be greater than 0 and quantity cannot be negative.");
					break;
				} else {
					// TODO: otherwise create the Product with the parameterized
					// constructor, store it at products[count] and increase count
					products[count] = new Product(name, price, quantity);
					count++;
					System.out.println("Product added successfully!");
				}
				break;
			case 2:
				// TODO: if count is 0 print a message, otherwise loop from 0 to
				// count - 1 and call display() on each product
				// (print the number i + 1 before each one)
				if (count == 0) {
					System.out.println("No products available.");
				} else {
					System.out.println("\nProduct List:");
					for (int i = 0; i < count; i++) {
						System.out.print((i + 1) + ". ");
						products[i].display();
					}
				}
				break;
			case 3:
				// TODO: loop over the stored products, add up stockValue()
				// and print the total (message if count is 0)
				if (count == 0) {
					System.out.println("No products available.");
				} else {

					double totalValue = 0;
					for (int i = 0; i < count; i++) {
						totalValue += products[i].stockValue();
					}

					System.out.println("Total stock price: " + totalValue);
				}

				break;
			case 4:
				// TODO: calculate the average price as a double and print it
				// also print it rounded down using an explicit cast
				if (count == 0) {
					System.out.println("No products available.");
				} else {

					double totalPrice = 0;
					for (int i = 0; i < count; i++) {
						totalPrice += products[i].getPrice();
					}

					System.out.println("Total stock price: " + totalPrice);
					double average = totalPrice / count;

					System.out.println("Average price: " + average);
					System.out.println("Rounded down: " + (int) average);
				}
				break;
			case 5:
				
				// TODO: check num is between 1 and count and extra is above 0,
				// otherwise print an error; then add extra to the quantity
				// of products[num - 1]

				if (count == 0) {
					System.out.println("No products available.");
					break;
				}

				System.out.print("Enter product number: ");
				int num = sc.nextInt();

				System.out.print("Enter quantity to add: ");
				int extra = sc.nextInt();
				sc.nextLine();

				if (num < 1 || num > count || extra <= 0) {

					System.out.println("Error: Invalid product number or quantity.");

				} else {
					Product product = products[num - 1];
					product.setQuantity( product.getQuantity() + extra );

					System.out.println("Product restocked successfully!");
				}

				break;
			case 6:

				// TODO: check n is between 1 and count (and the array is not full)
				// TODO: create a copy of products[n - 1] with the copy constructor,
				// add " (copy)" to the copy's name, store it at
				// products[count] and increase count

				if (count == 10) {
					System.out.println("Product array is full!");
					break;
				}

				if (count == 0) {
					System.out.println("No products available.");
					break;
				}

				System.out.print("Enter product number to duplicate: ");
				int duplicateNumber = sc.nextInt();

				if (duplicateNumber < 1 || duplicateNumber > count) {
					System.out.println("Error: Invalid product number.");

				} else {

					Product copy = new Product(products[duplicateNumber - 1]);

					copy.setName(copy.getName() + " (copy)");

					products[count] = copy;
					count++;

					System.out.println("Product duplicated successfully!");
				}

				break;
			case 0:
				System.out.println("Goodbye!");
				break;
			}
		} while (choice != 0);

		sc.close();
		System.out.println("Products created in total: " + Product.totalProducts);
	}
}
