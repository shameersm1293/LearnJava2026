package December_Java;

public class maximum {
public static void main(String[] args) {
	
	int[] arr = {10, 12, 99, 98, 78, 96,};
	
	int max =0;
	
	for(int i=0; i<arr.length; i++) {
		
		if(arr[i]> max) {
			
			max = arr[i];
		}
	}
	System.out.println(max);
	
	
	
}
}
