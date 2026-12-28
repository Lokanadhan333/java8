package lamda_expression;
/*LEVEL 1 – EASY

1. Create Supplier<String> that returns
   "Lokanadhan".

2. Create Supplier<Integer> that returns
   500.

3. Create Supplier<String> that returns
   "Welcome to Java".

4. Create Supplier<Double> that returns
   99.99.


LEVEL 2 – MEDIUM

5. Generate a random number between 1 and 100
   using Supplier<Integer>.

6. Generate a random six-digit OTP
   using Supplier<Integer>.

7. Generate a random four-digit password
   using Supplier<Integer>.

8. Use Supplier<LocalDate> to return
   the current date.


LEVEL 3 – CHALLENGE

9. Generate a random student ID between
   1000 and 9999 using Supplier<Integer>.

10. Generate a random email using
    Supplier<String> and a random number.*/
import java.util.function.Supplier;
import java.util.Random;
public class Practice_supplier_functional_interface {

	
	
	public static void main(String[] args) {
		Supplier<Integer> a = ()-> 500;
		System.out.println(a.get());
		Supplier<String> a1 = ()-> "lokanandhan";
		System.out.println(a1.get());

		
		Supplier<Double> a2 = ()-> 500.2;
		System.out.println(a2.get());

		
		Supplier<String> a3 = ()->"Welcome to java";
		System.out.println(a3.get());

		Supplier<Integer> a4 = ()-> 1+ new Random().nextInt(100);
		System.out.println(a4.get());

		Supplier<Integer> a5 = ()-> 100000+ new Random().nextInt(900000);
		System.out.println(a5.get());

		/*Supplier<Integer> a = (n)-> 500;
		Supplier<Integer> a = (n)-> 500;*/


		
	}
	
	
	
	
	
	
}
