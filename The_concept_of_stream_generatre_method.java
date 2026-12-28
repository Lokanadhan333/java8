package lamda_expression;
import java.util.stream.*;
public class The_concept_of_stream_generatre_method {
public  static void main(String[] args) {
	Stream.generate(()->"java").limit(5).forEach(System.out::println);
}
}
