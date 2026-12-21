package lamda_expression;
interface Messages{
	void display();
}
public class Lamda_expression_without_parameter {
	public static void main(String[] args) {
		Messages a = () ->{
			 System.out.println("hello");
		};
		a.display();
	}

}
