package lamda_expression;
import java.util.function.Function;
public class The_Concept_of_methods_in_function_interface {
	public static void main(String[] args) {
		Function<Integer, Integer> f1 = n-> n+10;
		Function<Integer, Integer> f2 = n-> n*2;
		System.out.println(f1.andThen(f2).apply(5));
		System.out.println(f1.compose(f2).apply(5));
		
	}

}
