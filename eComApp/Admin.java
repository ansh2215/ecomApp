package eComApp;

import java.util.Scanner;

public class Admin {
	
	public void use(ZCart app) {
		Scanner sc=new Scanner(System.in);
		//1.Store products
		//2.Remove a product with given ProductID
		//3.Count all Mobile Products
		System.out.println("Press 1 ==>To Store Products");
		System.out.println("Press 2 ==>To Remove Products");
		System.out.println("Press 3 ==>To Count All Mobile Products");
		int choice=sc.nextInt();
		switch(choice) {
			case 1:
				try {
					Product p=new ProductFactory().createProduct();
					System.out.println("Enter the Id: ");
					sc.nextLine();
					String id=sc.nextLine();
					app.addProduct(id, p);
				} catch (NoSuchProductOptionException e) {
					System.out.println(e.getMessage());
				}
				break;
			default:
				System.out.println("Invalid Option!");
			
			
		}
	}

}
