package stringHandling;

import java.util.Scanner;

public class MaxOccurence {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String : ");
		String str = sc.nextLine();
		int max =0;
		char maxChar = 0;
		int[] arr = new int [127];
		for(int i = 0;i<str.length();i++) {
			char c = str.charAt(i);
			arr[c] = arr[c]+1;
		}
		
		for(int i =0;i<str.length();i++) {
			char c = str.charAt(i);
			if(arr[c]>max){
				max = arr[c];
				maxChar = c;
				System.out.println("The max Occurence is "+maxChar+" :"+max);
				
			}
		}
		sc.close();

	}

}
