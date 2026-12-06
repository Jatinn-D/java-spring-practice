package firstProj;
import java.util.Scanner;
public class votingSystem {

	public static void main(String[] args) {
		int age;
		System.out.println("Enter your age:");
		try (Scanner ip = new Scanner(System.in)) {
			int userInput = ip.nextInt();
			age = userInput;
		}
		if (age>=18 && age<70) {
			System.out.println("Eligible to vote");
		}else if(age>=70) {
			System.out.println("Not in prime");
		}else {
			System.out.println("Go suck your lollipop");
		}
	}

}
