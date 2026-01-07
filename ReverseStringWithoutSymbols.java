package December_Java;

public class ReverseStringWithoutSymbols {
	
	public static void main(String[] args) {
		
		
		String s = "a#b3c*d!";
		
		String symbols = s.replaceAll("[a-zA-Z]","");
		
		int a = 0;
		
		int b = 2;
		
		int c = 4;
		
		int d = 6;
		
		a=d;
		b=c;
		c=b;
		b=a;
		
		System.out.println(a+b+c+d);
		
		
		
	}

}
