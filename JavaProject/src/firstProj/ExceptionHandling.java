package firstProj;

public class ExceptionHandling {

	public static void main(String[] args) {
		int divident = 10;
		int divisor = 5;
		
		try {
			System.out.println(divident/divisor);
		}
		catch (Exception e) {
			System.out.println("dude, wtf??");
		}
		finally {
			System.out.println("Cleaning your mess!!");
		}
	}

}