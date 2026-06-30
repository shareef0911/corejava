package com.arrays;

import java.util.Scanner;

public class SortedTarget {

	public static void main(String[] args) {
		
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter Size of Array : ");
		int size = sc.nextInt();
		
		int[] arr = new int[size];
		
		for(int i =0;i<size;i++) {
			System.out.println("Enter value of "+i+" Index value");
			arr[i] = sc.nextInt();
		}
		
		System.out.println("Enter Target Value : ");
		int target = sc.nextInt();
	
		int left = 0;
		int right = size-1;
		
		while(left<right) {
			if(arr[left]+arr[right]>target) {
				right--;
			}else if(arr[left]+arr[right]<target) {
				left++;
			}else if(arr[left]+arr[right]==target) {
				System.out.println(arr[left]+","+arr[right]);
				break;
			}else {
				System.out.println("No Pair Found");
			}
		}
		sc.close();
		
	}

}
