package com.arrays;

import java.util.Scanner;

public class SlidingWindow1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Size of Array : ");
		int size = sc.nextInt();

		int[] arr = new int[size];

		for (int i = 0; i < size; i++) {
			System.out.println("Enter value of " + i + " Index value");
			arr[i] = sc.nextInt();
		}

		System.out.println("Enter k Value : ");
		int k = sc.nextInt();

		int max = Integer.MIN_VALUE;
		int sum = 0;
		for(int i =0;i<arr.length;i++) {
			if(i>=k) {
				sum = sum-arr[(i-k)];
				sum += arr[i];
			}else {
				sum += arr[i];
			}
			if(sum>max) {
				max = sum;
			}
		}
		System.out.println(max);
		sc.close();

	}

}
