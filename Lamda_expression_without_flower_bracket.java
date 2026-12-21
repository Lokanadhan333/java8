package lamda_expression;
interface Calculators{
	int multiply(int a ,int b);
}

public class Lamda_expression_without_flower_bracket {
	public static void main(String[] args) {
		Calculators c = (a,b) -> a*b;
		System.out.println(c.multiply(10,10));
	}

}
