package lamda_expression;
/*### Java Lambda Expression – Practice Question 3

**Question: Find Square of a Number**

Write a Java program using a Lambda Expression to find the square of a number.

1. Create an interface named `Square`.
2. Declare an abstract method `calculate(int n)`.
3. Implement the method using a Lambda Expression.
4. Return the square of the given number.
5. Print the result.

**Expected Output:**

```text
Square = 25
```*/
interface Square{
	 int calculate(int n);
}
public class Practise_lamda_expression_problem3 {
	public static void main(String[] args) {
		Square z = (n)-> { 
			return n*n;
			
		};
		System.out.println(z.calculate(5));
	}

}
