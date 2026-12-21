package lamda_expression;
/*## Java Lambda Expression – Practice Question 1

**Question:**

Write a Java program using a Lambda Expression to implement a Functional Interface.

1. Create an interface named `MyInterface`.
2. Declare an abstract method named `show()`.
3. Implement the `show()` method using a Lambda Expression.
4. Inside the method, print `"Welcome to Java Lambda Expression"`.
5. Call the method using the interface reference variable.

**Expected Output:**

```text
Welcome to Java Lambda Expression
```*/
interface MyInterface{
	void show();
}
public class Practise_lamda {
	public static void main(String[] args) {
		MyInterface a = () ->{
			System.out.println("Welcome to java Lamda Expression");
		};
		a.show();
	}

}
