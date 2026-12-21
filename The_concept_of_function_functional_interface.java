package lamda_expression;
import java.util.function.Function;
public class The_concept_of_function_functional_interface {
	
	public static void main(String[] args) {
		Function<Integer,Integer> s = n -> n*n;
		System.out.println(s.apply(5));
		System.out.println(s.apply(10));
	}

}
