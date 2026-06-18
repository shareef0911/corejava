package com.collections;

import java.util.IdentityHashMap;
import java.util.Map;
// IdentityHashMap works with == operator
public class TestDemo12 {

	public static void main(String[] args) {
		
		Map<String ,String > map = new IdentityHashMap<>();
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
