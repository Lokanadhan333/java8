package lamda_expression;
/*## Java Lambda Expression – Practice Question 4

**Question: Check Even or Odd**

Write a Java program using a Lambda Expression to check whether a number is even or odd.

1. Create an interface named `Check`.
2. Declare an abstract method `verify(int n)`.
3. Implement the method using a Lambda Expression.
4. Return `true` if the number is even; otherwise, return `false`.
5. Print the result.

**Expected Output:**

```text
Is Even: true
```*/
interface Check{
	boolean verify(int n);
}
public class Practice_lamda_expression_problem4 {
	public static void main(String[] args) {
		Check a =(n)->{
			if(n%2==0) {
				return true;
			}
			else {
				return false;
			}
		};
		System.out.println(a.verify(3));
	}

}
