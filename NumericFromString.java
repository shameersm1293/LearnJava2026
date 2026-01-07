package December_Java;

import java.util.ArrayList;
import java.util.List;

public class NumericFromString {

	public static void main(String[] args) {
		
	
	
	String[] str = {"123","false","1true123","6458"};
	
	List<String> list = new ArrayList<>();
	
	for(String s : str) {
		
		if(s.matches("\\d+")) {
			
			list.add(s);
		}
	}
System.out.println(list);
	

	
}
}
