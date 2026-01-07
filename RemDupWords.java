package December_Java;

import java.awt.SystemColor;
import java.util.LinkedHashSet;
import java.util.Set;

public class RemDupWords {

	public static void main(String[] args) {
		
		String s = "Java is awesome, awesome is Java";
		
		String[] str = s.split(" ");
		
		Set<String> set = new LinkedHashSet<>();
		
		for(String sr : str) {
			
			set.add(sr);
		}
		System.out.println(set);
	}
}
