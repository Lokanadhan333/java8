package lamda_expression;

interface Calculator{
	int add(int a, int b);
}
public class Lamda_expression_with_2_parameter {
	public static void main(String[] args) {
		Calculator c = (a,b) -> {
			return a+b;
			
		};
		System.out.println(c.add(100,100));
	}

}
