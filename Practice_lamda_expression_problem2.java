package lamda_expression;
/*## Java Lambda Expression – Practice Question 2

**Question: Addition of Two Numbers**

Write a Java program using a Lambda Expression to add two numbers.

1. Create an interface named `Addition`.
2. Declare an abstract method `add(int a, int b)`.
3. Implement the method using a Lambda Expression.
4. Return the sum of two numbers.
5. Print the result.

**Expected Output:**

```text
Sum = 30
```*/
interface Addition{
	int add(int a ,int b);
	
	
}
public class Practice_lamda_expression_problem2 {
	public static void main(String[] args) {
		Addition c =(a,b) -> {
			return a+b;
			
		};
		System.out.println(c.add(1, 2));
	}

}
