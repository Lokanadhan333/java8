package lamda_expression;
import java.util.*;
import java.util.stream.*;
public class Stream_distinct_method {
public static void main(String[] args) {
	List<Integer> number= Arrays.asList(10,20,10,20,10,30,40);
	number.stream()
	.distinct()
	.forEach(System.out::println);
}
}
;
