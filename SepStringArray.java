package December_Java;

import java.util.LinkedList;
import java.util.List;

public class SepStringArray {
	
	public static void main(String[] args) {
		
		String[] arr = {"sam", "12345", "sam243", "ram", "126"};
		
		List<String> string = new LinkedList<>();
		List<Integer> numbers = new LinkedList<>();
		
		for(String s : arr) {

			if (s.matches("\\d+")) {
				numbers.add(Integer.parseInt(s));
				
			}
			else {
				string.add(s);
			}
			
				
//			}

		
			}
		System.out.println(string);
		System.out.println(numbers);
	}

}
