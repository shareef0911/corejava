package com.accessmodifier01;

import java.util.Scanner;

public class Bill {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter customer Type : ");
		String str = sc.next();
		
		System.out.println("Enter Amount : ");
		double amount = sc.nextDouble();
		Discount d = new RegularCustomer();
		Discount d1 = new PremiumCustomer();
		
		if(str.equalsIgnoreCase("regular")) {
			System.out.println(d.discount(amount));
		}else if(str.equalsIgnoreCase("premium")) {
			System.out.println(d1.discount(amount));
		}else {
			System.err.println("Customer Type Not Found");
		}
		sc.close();
	}

}
