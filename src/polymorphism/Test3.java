package polymorphism;

import java.util.Scanner;

public class Test3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("enter the base :");
		double base =sc.nextDouble();
		System.out.println("enter the height :");
		double height = sc.nextDouble();
		System.out.println("Triangle area : "+ findarea(base,height));
		System.out.println("Enter the radius");
		double r = sc.nextDouble();
		System.out.println("circle area :"+findarea(r));

		
		sc.close();
		



	}



	private static double findarea(double base, double height) {
		// TODO Auto-generated method stub
		return 0.5 * base*height;
	}

	private static double findarea(double radius) {
		// TODO Auto-generated method stub
		return Math.PI*radius*radius;
	}





}
