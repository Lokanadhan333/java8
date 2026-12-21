package lamda_expression;
import java.util.function.Supplier;
import java.util.Random;
public class Otp_generation_by_using_consumer_interface {
	public static void main(String[] args) {
		Supplier<Integer> random=() -> new Random().nextInt(1000000);
		System.out.println(random.get());
	
	
	
	
	
	
	}

}
