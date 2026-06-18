package com.arrays;

public class ArrayWithObject {

	public static void main(String[] args) {
		Object[] arr = { 10, 20, new Object[] { 30, 40, new Object[] { 50 } } };
		int count = 0;
		for (Object o : arr) {
			if (arr instanceof Object) {
				count += (Integer) o;
			} else {
				count += (Integer) o;
			}
		}
		System.out.println(count);

	}

}
