package gut;
public class SecondLargest {

	public static void main(String[] args) {
		int[] arr = { 5, 67,32,25,54};

		int max = Integer.MIN_VALUE;
		int secondMax = Integer.MIN_VALUE;
		boolean status = false;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > max) {
				secondMax = max;
				max = arr[i];
			} else if (arr[i] > secondMax && arr[i] != max) {
				secondMax = arr[i];
				status = true;
			}
		}

		if (!status) {
			System.out.println("Max Element : " + max);
			System.out.println("No Second Element Found");
		} else {
			System.out.println("Max Element : " + max);
			System.out.println("Second Max Element : " + secondMax);
		}
	}

}
