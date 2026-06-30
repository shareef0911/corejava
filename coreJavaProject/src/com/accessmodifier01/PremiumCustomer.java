package com.accessmodifier01;

public class PremiumCustomer implements Discount{

	@Override
	public double discount(double amount) {
		
		amount = amount * 0.6;
		return amount;
	}

}
