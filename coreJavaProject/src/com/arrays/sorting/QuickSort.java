package com.arrays.sorting;

import java.util.Arrays;

public class QuickSort {

	public static void main(String[] args) {
		int[] arr = {10, 7, 8, 9, 1, 5};
		
		quickSort(arr,0,arr.length-1);
		
		System.out.println("after sorting");
		System.out.println(Arrays.toString(arr));
	}

	private static void quickSort(int[] arr, int low, int high) {
		if(low<high) {
			int pivotIndex = partition(arr,low,high);
			
			quickSort(arr,low,pivotIndex-1);
			quickSort(arr,pivotIndex+1,high);
			
		}
		
		
	}

	private static int partition(int[] arr, int low, int high) {
		int pivot = arr[low];
		int start = low;
		int end = high;
		
		while(start< end) {
			while(start < end && arr[start]<pivot) {
				start++;
			}
			while(arr[end]>pivot) {
				end--;
			}
			if(start<end) {
				swap(arr,start,end);
			}
		}
		return end;
	}

	private static void swap(int[] arr, int start, int end) {
		int temp = arr[start];
		arr[start] = arr[end];
		arr[end] = temp;
 		
	}

}
