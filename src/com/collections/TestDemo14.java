package com.collections;

import java.util.Map;
import java.util.WeakHashMap;

public class TestDemo14 {

	public String toString() {

		return "Baji";
	}

	public static void main(String[] args) {

		Map<Object, Integer> map = new WeakHashMap<>();

		TestDemo13 t = new TestDemo13();
		
		map.put(t, 63);
		System.out.println(map);
		
		t = null; 
		System.out.println(map);

	}

}
