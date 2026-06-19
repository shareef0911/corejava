package com.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Practice {

	public static void main(String[] args) {
	
		int[] arr = {1,2,3,4,5,6,7,8,9};
		
		int b = 127;
		System.out.println(b);
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter how Many Rotation you want : ");
		int rotation = sc.nextInt();
		int rotation1 = rotation%arr.length;
		
		arrayNotation(arr,rotation1);
		System.out.println(Arrays.toString(arr));
		sc.close();
	}
	public static void arrayReverse(int[] arr,int start,int end) {
		int temp =0;
		
		while(start<end){
			temp = arr[start];
			arr[start] = arr[end];
			arr[end] = temp;
			start++;
			end--;
		}
	}
	public static void arrayNotation(int[] arr,int r) {
		
		arrayReverse(arr,0,arr.length-1);
		arrayReverse(arr,0,r-1);
		arrayReverse(arr,r,arr.length-1);
	}

}
