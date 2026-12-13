package polymorphism;

public class Test1 {

	public static void main(String[] args) {
		Test1 t = new Test1();
		t.add();
//		t.add(100L);
		t.add(1000);
		t.add('A');
	}

	private void add(int a) {
		System.out.println("no arg int add method called!!");

	}

	void add() {
		System.out.println("No arg method called!!");
	}

//	void add(char a) {
//		System.out.println("one arg char add method called!!");

}
