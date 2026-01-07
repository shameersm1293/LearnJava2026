package December_Java;

import java.util.LinkedHashMap;
import java.util.Map;

public class CountRepeatedCharacters {
	
	public static void main(String[] arg){

	String s ="Selenium";
	
	char[] ch = s.toCharArray();

	Map<Character, Integer> map = new LinkedHashMap<>();
	
	int count =1;
	
	for(Character ss: ch) {
		
		if(!map.containsKey(ss)) {
		map.put(ss, count);
		
		}else {
			map.put(ss, map.get(ss)+1);
		}
		
	}
	for(Character x : map.keySet()) {
		System.out.println(x+"="+map.get(x));
	}

	
	}
}
