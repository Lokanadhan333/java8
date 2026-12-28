package lamda_expression;
import java.util.stream.*;
import java.util.*; //for import list
public class Stream_methods {
public static void main(String[] args) {
	/*List<Integer> numbers = Arrays.asList(10,20,15,30,25,40,50);
	numbers.stream()*/
	Stream<Integer> n1=Stream.of(10,15,20,25,30,40,50);
	n1.filter(n -> n%2==0)
	.forEach(System.out::println);
}
}
