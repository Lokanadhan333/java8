package lamda_expression;
import java.util.function.Consumer;
public class consumer_interface {
public static void main(String[] args) {
	Consumer<String> s = name -> System.out.println("student"+name );
	s.accept("chandan");
}
}
