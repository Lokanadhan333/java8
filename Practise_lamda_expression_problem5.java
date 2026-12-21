package lamda_expression;
/*## Java Lambda Expression – Practice Question 5

**Question: Find Maximum Number**

Write a Java program using a Lambda Expression to find the largest of two numbers.

1. Create an interface named `Maximum`.
2. Declare an abstract method `findMax(int a, int b)`.
3. Implement the method using a Lambda Expression.
4. Return the largest number.
5. Print the result.

**Expected Output:**

```text
Maximum = 50
```*/
interface Maximum{
	int findMax(int a ,int b);
}
public class Practise_lamda_expression_problem5 {
	public static void main(String[] args) {
		Maximum c =(a,b)->{
			if(a>b) {
				return a;
			}
			
			else {
				return b;
			}
		};
		System.out.println(c.findMax(100,8888));
	}

}
