package streamapi;

import java.util.Arrays;
import java.util.List;

//Find Square of Each Number Using map()
public class Test5 {
	public static void main(String[] args) {

        List<Integer> numbers =
                Arrays.asList(2, 3, 4, 5);

        numbers.stream()
               .map(n -> n * n)
               .forEach(System.out::println);
    }
}
