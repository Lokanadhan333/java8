package lamda_expression;

import java.util.function.Consumer;
public class Practise_consume_problem1 {
	public static void main(String[] args) {
		/*Consumer<String> a = (name)->System.out.println(name);
		a.accept("loka");
	*/
		Consumer<Integer> a = (name)-> System.out.println(name*name);
		a.accept(5);
	}
}
