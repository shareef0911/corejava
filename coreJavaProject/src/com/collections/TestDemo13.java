package com.collections;

import java.util.HashMap;
import java.util.Map;

public class TestDemo13 {

	@Override
	public String toString() {

		return "Baji";
	}

	public static void main(String[] args) {

		Map<Object, Integer> map = new HashMap<>();

		TestDemo13 t = new TestDemo13();
		
		map.put(t, 63);
		System.out.println(map);
		
		t = null; 
		System.out.println(map);

	}

}
