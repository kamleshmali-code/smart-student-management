package streamapi;

import java.util.Arrays;
import java.util.List;

//Count Elements Using count()
public class Test8 {
	  public static void main(String[] args) {

	        List<Integer> numbers =
	                Arrays.asList(10, 20, 30, 40, 50);

	        long count = numbers.stream().count();

	        System.out.println("Total Elements: " + count);
	    }
}
