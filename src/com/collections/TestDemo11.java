package com.collections;

import java.util.HashMap;
import java.util.Map;

// HashMap is internally  working with equals() method 

public class TestDemo11 {

	public static void main(String[] args) {
		Map<String,String> map = new HashMap<String,String>();
		
		String s1 = "Baji";
		String s2 = "Baji";
		
		map.put(s1, null);
		map.put(s2,"Shareef");
		
		String s3 = new String("Shareef");
		String s4 = new String("Shareef");
		
		map.put(s3, s4);
		map.put(s4, s3);
		
		System.err.println(map);

	}

}
