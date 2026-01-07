package December_Java;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class SortArray1to0 {
	public static void main(String[] args) {
		
		
        int[] arr = {0,0,1,2,3,4,5,6,7,8,9};
        
        List<Integer> zeros = new LinkedList<>();
        List<Integer> nonZeros = new LinkedList<>();
        
        for(int num: arr) {
        	
        	if(num == 0 ) {
        		zeros.add(num);
        	}
        	else {
        		nonZeros.add(num);
        	}
        	
        }

        Collections.sort(nonZeros);
        
        StringBuilder sb = new StringBuilder();
        
        for(int num : nonZeros) {
        	sb.append(num);
        }
        for(int num : zeros) {
        	sb.append(num);
        }
        System.out.println(sb.toString());
       }
        
        
	

}
