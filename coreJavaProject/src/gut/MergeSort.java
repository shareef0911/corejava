package gut;

import java.util.Arrays;

public class MergeSort {

	public static void main(String[] args) {
		int[] arr = { 38, 27,38, 43, 3, 9, 82, 10 };

		divide(arr);
		
		System.out.println(Arrays.toString(arr));

	}

	static void divide(int[] arr) {
		if (arr.length <= 1) {
			return;
		}

		int[] left = new int[arr.length / 2];
		int[] right = new int[arr.length - left.length];

		int i;

		for (i = 0; i < left.length; i++) {
			left[i] = arr[i];
		}

		for (int j = 0; j < right.length; j++) {
			right[j] = arr[i];
			i++;
		}

		divide(left);
		divide(right);
		
		merge(arr,left,right);

	}

	static void merge(int[] arr, int[] l, int[] r) {
		int i = 0;
		int j = 0;
		int k = 0;
		while (j < r.length && i < l.length) {
			if (l[i] < r[j]) {
				arr[k++] = l[i++];
			} else {
				arr[k++] = r[j++];
			}
		}

		while (i < l.length) {
			arr[k++] = l[i++];
		}

		while (j < r.length) {
			arr[k++] = r[j++];
		}

	}

}
