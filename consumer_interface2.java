package lamda_expression;
import java.util.function.Consumer;
public class consumer_interface2 {
	public static void  main(String[] args) {
		Consumer<String> s = name -> System.out.println("student:"+name);
		s.accept("XYZ");
		Consumer<Integer> s1 = names -> System.out.println("marks:"+names);
		s1.accept(85);
	}

}
