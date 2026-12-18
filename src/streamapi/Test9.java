package streamapi;

import java.util.Arrays;
import java.util.List;

//Find Maximum and Minimum Number
public class Test9 {
	 public static void main(String[] args) {

	        List<Integer> numbers =
	                Arrays.asList(10, 50, 20, 80, 30);

	        int max = numbers.stream()
	                         .max(Integer::compareTo)
	                         .orElse(0);

	        int min = numbers.stream()
	                         .min(Integer::compareTo)
	                         .orElse(0);

	        System.out.println("Maximum: " + max);
	        System.out.println("Minimum: " + min);
	    }
}
