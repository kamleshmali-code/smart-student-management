package streamapi;
import java.util.Arrays;
import java.util.List;


//Print All Elements Using Stream API
public class Test2 {
	public static void main(String[] args) {

        List<Integer> numbers =
                Arrays.asList(10, 20, 30, 40, 50);

        numbers.stream()
               .forEach(System.out::println);
    }
}
