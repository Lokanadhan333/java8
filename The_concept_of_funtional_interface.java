package lamda_expression;
@FunctionalInterface
interface Messagess{
	void show();
}
public class The_concept_of_funtional_interface {
	public static void main(String[] args) {
		Messagess m = new Messagess() {
			public void show() {
				System.out.println("i am sanjana");
			}
		};
		m.show();
	}

}
