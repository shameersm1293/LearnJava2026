package December_Java;

import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicateCharacters {
	
	public static void main(String[] args) {
		
		String s= "Selenium";
		
		String s1 = s.toLowerCase();
//		char[] s1 = s.toCharArray();
		
		char[] s2 = s1.toCharArray();

		Set<Character> set = new LinkedHashSet<>();
		
		
		for(Character s3: s2) {
			
			set.add(s3);
			
		}
		System.out.println(set);

		
		
		
	}

}
