package sathwik.java;

import java.util.Scanner;

public class Foodordering {

	public static void main(String[] args) {
		Scanner sc =  new Scanner(System.in);
		int choice,price=0,quantity;
		String item = " ";
		do {
		System.out.println("Food Menu");
		
		System.out.println("1,Pizza,200");
		System.out.println("2,Burger,120");
		System.out.println("3,Biryani,180");
		System.out.println("4,Noodles,100");
		System.out.println("5,Exit");

		
		System.out.println("Enter your choice");
		choice = sc.nextInt();
		switch(choice) {
		case 1:
		
		item = "Pizza";
		price = 200;
		break;
		
		case 2:
			
			item = "Burger";
			price = 120;
			break;
			
	case 3:
			
			item = "Biryani";
			price = 180;
			break;
			
	case 4:
		
		item = "Noodles";
		price = 100;
		break;
		
	case 5:
		System.out.println("Thank you for ordering");
		continue;
		

		
		default:
			System.out.println("Invalid");
			sc.close();
			return;
		}
			System.out.println("Enter quantity:");
			quantity = sc.nextInt();
		    int total = price * quantity;
			
			System.out.println("Bill Details");
			System.out.println("item name :"+ item);
			System.out.println("price:"+price);
			System.out.println("quantity:"+quantity);
			System.out.println("Total Bill:Rs."+total);
		}while(choice!=5);
		
            
			sc.close();




			

			
		
			
			
			
	}
		




		

		
	}


