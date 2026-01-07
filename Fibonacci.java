package December_Java;

public class Fibonacci {

	public static void main(String[] args) {
		
		int a =0;
		
		int b = 1;
		
//		int c =1;
		//int abc
		
		for(int i =1; i<8; i++) {
			
			int c = a+b;
			a=b;
			b=c;

			System.out.println(a);

		}
		
		
		
	}
}
