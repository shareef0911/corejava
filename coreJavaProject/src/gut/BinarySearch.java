package gut;
import java.util.Scanner;
public class BinarySearch {

	public static void main(String[] args) {

		int[] arr = {10,20,30,40,50,60,70};
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter search element");
		int target = sc.nextInt();
		
		int start = 0;
		int end = arr.length-1;
		
		search(arr,start,end,target);
		
		sc.close();
		
		

	}
	public static void search(int[] arr,int start,int end,int target){
		
		int mid = (start+end)/2;
		
		
		if(target == arr[mid]) {
			System.out.println("The Target Element is Found in :"+mid );
			return;
		}
		else if(arr[mid]<target){
			start = mid+1;
		}else {
			end = mid-1;
		}
		if(start > end) {
			System.out.println("The Target Element is Not Found !!");
			return;
		}
		search(arr,start,end,target);
		
	}

}
