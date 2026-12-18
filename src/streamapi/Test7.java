package streamapi;

import java.util.Arrays;
import java.util.List;

//Remove Duplicate Elements Using distinct()
public class Test7 {
	 public static void main(String[] args) {

	        List<Integer> numbers =
	                Arrays.asList(10, 20, 10, 30, 20, 40);

	        numbers.stream()
	               .distinct()
	               .forEach(System.out::println);
	    }
}
