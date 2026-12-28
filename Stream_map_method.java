package lamda_expression;
import java.util.*;

public class Stream_map_method {
	public static void main(String[] args ) {
		List<String> names = Arrays.asList("java","python","spring");
		names.stream()
		.map(String::toUpperCase)
		.forEach(System.out::println);
	}

}
