package lamda_expression;



public class The_concept_of_lamda_expression {
	public static void main(String[] args) {
		Runnable r =() -> {    // Runnable is a thread
			
			System.out.println("hello");		
	};
	//Thread t = new Thread();
	//t.start();
	r.run();
	}

}
