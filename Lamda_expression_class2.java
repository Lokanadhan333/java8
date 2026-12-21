package lamda_expression;

interface Message {
	void display(String name);
}



class Lamda_expression_class2 {
	public static void main(String[] args) {
	//Message m = (name) ->{
		//or 
		Message m = name ->{

		
		System.out.println("Welcome to " +name);
		};
		m.display("java");
		
	
	
	}

}
