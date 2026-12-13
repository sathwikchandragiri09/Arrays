package com.oops.inheritance;

class Employees {
	int id;
	String name;
	Address address;

	public Employees(int id, String name, Address address) {

		this.id = id;
		this.name = name;
		this.address = address;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", address=" + address + "]";
	}

}
class Address {

	String city;

	public Address(String city) {
		this.city = city;
	}
	
	 public String toString() {
	        return city;
	    }


}

class Employee{
	public static void main(String[] args) {

		Address add = new Address("Hyderabad");
		Employees emp1 = new Employees(1, "sathwik", add);
		System.out.println(emp1.id);
		System.out.println(emp1.name);
		
		System.out.println(emp1.address.city);
		System.out.println(emp1);

	}
}

