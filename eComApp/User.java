package eComApp;

import java.util.Scanner;

public class User {
	
	public void use(ZCart app) {
		Scanner sc=new Scanner(System.in);
		//1.Access all Products
		//2.Access all shirt Products (Use instanceof keyword in loop)
		System.out.println("Press 1==>To access all products");
		System.out.println("Press 2==> To access all Shirts Products");
		int choice=sc.nextInt();
		switch(choice) {
			case 1:
				app.accessAllProducts();
				break;
			default:
				System.out.println("Invalid Choice!");
		}
		
		
	}

}
