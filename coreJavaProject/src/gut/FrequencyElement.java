package gut;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public class FrequencyElement {

	public static void main(String[] args) {
		//1,2,2,3,1,4,2	
		List<Integer> l1 = new ArrayList<>();
		l1.add(1);
		l1.add(2);
		l1.add(2);
		l1.add(3);
		l1.add(1);
		l1.add(4);
		l1.add(2);
		
		Map<Integer,Integer> m1 = new HashMap<>();
		
		for(Integer l : l1) {
			if(m1.containsKey(l)) {
				m1.put(l,m1.get(l)+1);
			}else {
				m1.put(l, 1);
			}
		}
		
		Set<Entry<Integer,Integer>> entry = m1.entrySet();
		
		for(Entry entrie:entry) {
			System.out.println(entrie.getKey()+"->"+entrie.getValue());
		}

	}

}
