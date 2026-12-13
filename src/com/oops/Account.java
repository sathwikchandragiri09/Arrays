package com.oops;
import java.util.*;
public class Account {
	private long accountnumber;
	private double balance;
	private String name;
	private String getAccountnumber;
	private String getbalance;

	public void setaccountnumber(long accountnumber) {
		this.accountnumber = accountnumber;
	}

	public long getaccountnumber() {
		return accountnumber;
	}

	public void setbalance(double balance) {
		this.balance = balance;
	}

	public double getbalance() {
		return balance;

	}

	public void setName(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Account a = new Account();
		a.setaccountnumber(83582638);
		a.setbalance(100000.00);
		a.setName("Sathwik");

		System.out.println("Accountnumber:" + a.getAccountnumber);
		System.out.println("balance: " + a.getbalance);
		System.out.println("customername: " + a.getName());

	}

}
