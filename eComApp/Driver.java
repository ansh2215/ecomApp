package eComApp;

import java.util.Scanner;

public class Driver {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		ZCart app=new ZCart();
		do {
		
			System.out.println("Press 1 For==> Admin");
			System.out.println("Press 2 for==> User");
			int choice=sc.nextInt();
			switch(choice) {
				case 1:
					Admin a1=new Admin();
					a1.use(app);
					break;
				case 2:
					User u1=new User();
					u1.use(app);
					break;
				default:
					System.out.println("Invalid choice Entered!");
			}
		}while(true);
		//System.out.println("===Application Ends===");
	}

}
