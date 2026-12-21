package lamda_expression;
import java.util.function.Predicate;


public class The_concept_of_predicate_interface {
	
	
	
	
	public static void main(String[] args) {
		Predicate<Integer> checkEven = n -> n%2 ==0;
		System.out.println(checkEven.test(10));
		System.out.println(checkEven.test(1));

	}

}
