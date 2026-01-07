package December_Java;

import java.util.HashSet;
import java.util.Set;

public class PrintDCharacters {

	public static void main(String[] args) {
		
		String s = "Selenium";
		
		char[] ch = s.toCharArray();
//		int count =0;
//		
//		for(int i=0; i<s.length(); i++) {
//			
//			for(int j=i+1; j<s.length(); j++) {
//				count =1;
//				
//				if(s.charAt(i)==s.charAt(j)) {
//					count++;
//
//					System.out.print(s.charAt(j));
//					System.out.println(count);
//				}
//			}
//			
//		}
		
		Set<Character> seen = new HashSet<>();
		Set<Character>dup = new HashSet<>();
		for(char ss: ch) {
		if(!seen.add(ss)) {
			dup.add(ss);
			System.out.println(dup);

		}
	}
}}
