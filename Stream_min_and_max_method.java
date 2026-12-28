package lamda_expression;
import java.util.*;
public class Stream_min_and_max_method {
	public static void main(String[] args) {
		List<Integer> number=Arrays.asList(50,20,2,4);
		int min=number.stream()
				.min(Integer::compareTo)
				.orElseThrow();
		System.out.println(min);
		int mix =number.stream()
				.max(Integer::compareTo)
				.orElseThrow();
		System.out.println(mix);
		
	}

}
