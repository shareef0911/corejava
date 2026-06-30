package gut;

public class ThirdLargest {

	public static void main(String[] args) {
		int[] arr = {10,20,4,45,99};
		
		int max = Integer.MIN_VALUE;
		int secondMax = Integer.MIN_VALUE;
		int thirdMax = Integer.MIN_VALUE;
		
		for(int i = 0;i<arr.length;i++) {
			if(arr[i]>max) {
				thirdMax = secondMax;
				secondMax = max;
				max = arr[i];

			}else if(arr[i] > secondMax && arr[i] != max) {
				thirdMax = secondMax;
				secondMax = arr[i];

			}else if(arr[i]>thirdMax && arr[i] != secondMax) {
				thirdMax = arr[i];
			}
		}
		System.out.println("--------------------------------------");
		System.out.println("Max element is : "+max);
		System.out.println("The Second Max Element is : "+secondMax);
		System.out.println("The Third Max Element is : "+thirdMax);
		System.out.println("--------------------------------------");

	}

}
