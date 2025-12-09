package eComApp;

import java.util.Scanner;

public class ProductFactory {
	
	public  Product  createProduct() throws NoSuchProductOptionException {
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter the Product name: ");
			String productName=sc.nextLine();
		switch(productName.toLowerCase()) {
			case "shirt":
				System.out.println("Enter Brand: ");
				String brand=sc.nextLine();
				System.out.println("Enter Price: ");
				double price=sc.nextDouble();
				System.out.println("Enter Size: ");
				int size=sc.nextInt();
				return new Shirt("clothings", brand, price, "men's", size, "Red", "Full");
			case "mobile":
				//provide all details
				return new Mobile();
			default:
				System.out.println("Such Product can't be created!");
				throw new NoSuchProductOptionException(productName+" can't be created!");
		}
		
		
	}

}
