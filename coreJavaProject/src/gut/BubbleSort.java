package gut;
//adjacent elements we perform
import java.util.Arrays;
public class BubbleSort {

	public static void main(String[] args) {
		int[] arr = {5,3,8,4,2};
		
		sorting(arr);
		System.out.println(Arrays.toString(arr));

	}
	public static void sorting(int[] arr) {
		int temp =0;
		for(int i = 0;i<arr.length;i++) {
			boolean status = false;
			for(int j = 0;j<arr.length-i-1;j++) {
				if(arr[j]>arr[j+1]) {
					temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
					status = true;
				}
			}
			if(!status) {
				return;
			}
		}
		
	}

}
