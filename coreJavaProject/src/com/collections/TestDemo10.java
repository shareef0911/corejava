package com.collections;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.Set;

public class TestDemo10 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String");
		String str = sc.nextLine();
		
		char[] ch = str.toCharArray();
		Map<Character,Integer> m = new LinkedHashMap<>();
		
		
		for(char c : ch) {
			if(m.containsKey(c)) {
				m.put(c, m.get(c)+1);
			}else {
				m.put(c, 1);
			}
			
		}
		
		Set<Entry<Character,Integer>> entry = m.entrySet();
		
		for(Entry<Character,Integer> en :entry ) {
			System.out.println(en.getKey() +":"+en.getValue() );
		}
		sc.close();
	}

}
