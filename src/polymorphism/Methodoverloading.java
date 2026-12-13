package polymorphism;

public class Methodoverloading {

	public static void main(String[] args) {
		System.out.println("main method started");
		welcome("Sathwik");
//		info(null);
		
		System.out.println("main method ended");



	}

	private static void welcome(String string) {
		System.out.println("string is called");

		
	}

}
