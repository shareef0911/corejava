package com.collections;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.Map.Entry;

public class TestDemo15 {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter a String : ");
		String str1 = sc.nextLine();
		
		System.out.println("Enter a String to check anagram : ");
		String str2 = sc.nextLine();
		
		char[] ch = str1.toCharArray();
		
		char[] ch1 = str2.toCharArray();
		
		
		Map<Character,Integer> map = new LinkedHashMap<>();
		
		for(char c : ch) {
			if(map.containsKey(c)) {
				map.put(c, map.get(c)+1);
			}else {
				map.put(c, 1);
			}
		}
		
		Map<Character,Integer> map1 = new LinkedHashMap<>();
		
		for(char c : ch1) {
			if(map1.containsKey(c)) {
				map.put(c, map1.get(c)+1);
			}else {
				map1.put(c, 1);
			}
		}
		boolean status = false;
		Set<Entry<Character,Integer>> entries = map.entrySet();
		//Set<Entry<Character,Integer>> entrie = map1.entrySet();
		for(Entry<Character,Integer> en : entries) {
			if(map1.containsKey(en.getKey())) {
				status = true;
			}else {
				status = false;
				return;
			}
		}
		if(status) {
			System.out.println("The String is Anagram");
		}else {
			System.out.println("The String is not a Anagram");
		}
		sc.close();
		

	}

}
