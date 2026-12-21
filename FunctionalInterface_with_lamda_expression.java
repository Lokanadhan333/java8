package lamda_expression;
interface M{
	void  show();
}
public class FunctionalInterface_with_lamda_expression {
	public static void main(String[] args ) {
		M a =()->{
			System.out.println("i am sanjana");
		};
		a.show();
	}

}
