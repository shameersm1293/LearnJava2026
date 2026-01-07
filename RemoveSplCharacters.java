package December_Java;

public class RemoveSplCharacters {
	
	public static void main(String[] args) {
		
		String s = "sham%km*kk+_+";

		String s1 = s.toLowerCase().replaceAll("[a-zA-Z]","");
		
		char[] s2 = s1.toCharArray();
		
//		for(int i=0; i<s1.length(); i++) {
			
			for(Character s3:s2) {
				System.out.println(s3);
				
			}
			
			
		}
		
	}

//}
