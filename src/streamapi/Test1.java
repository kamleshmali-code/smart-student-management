package streamapi;

import java.util.Arrays;
import java.util.List;

public class Test1 {

	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(10, 20, 30, 40);

		for (Integer n : numbers) {
		    if (n > 20) {
		        System.out.println(n);
		    }
		}

		System.out.println("=============================");
		List<Integer> numbers2 = Arrays.asList(10, 20, 30, 40);

		numbers2.stream()
		       .filter(n -> n > 20)
		       .forEach(System.out::println);
		       
	}
}
