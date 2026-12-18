package streamapi;

import java.util.Arrays;
import java.util.List;
//Find Names Starting with A
public class Test11 {
	 public static void main(String[] args) {

	        List<String> names =
	                Arrays.asList("Amit", "Rahul", "Ankit",
	                              "Kamlesh", "Ajay");

	        names.stream()
	             .filter(name -> name.startsWith("A"))
	             .forEach(System.out::println);
	    }
}
