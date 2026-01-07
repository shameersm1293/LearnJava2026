package December_Java;

import java.util.LinkedHashMap;
import java.util.Map;

public class CountTheStrings {
	public static void main(String[] args) {
		
		String s = "Java is a java program of the a program";
		
		s = s.toLowerCase();
		String[] x = s.split(" ");

		Map<String, Integer> map = new LinkedHashMap<>();
		
				
		int count = 1;
		
		for(String y : x) {
			if(!map.containsKey(y)) {
				map.put(y, count);
			}
			else {
				map.put(y, map.get(y)+1);
			}
			
		}
		 for(String xx : map.keySet()) {
			 System.out.println(xx+"="+map.get(xx));
		 }
	}

}
