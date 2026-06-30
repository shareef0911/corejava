package com.accessmodifier01;

public class RegularCustomer implements Discount{

	@Override
	public double discount(double amount) {
		amount = amount * 0.8;
		return amount;
	}

}
