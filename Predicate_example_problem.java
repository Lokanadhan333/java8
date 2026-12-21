package lamda_expression;
import java.util.function.Predicate;
public class Predicate_example_problem {
	public static void main(String[] args) {
	Predicate<Integer> result = marks -> marks>=40;
	System.out.println(result.test(40));
	System.out.println(result.test(4));
	}

}
