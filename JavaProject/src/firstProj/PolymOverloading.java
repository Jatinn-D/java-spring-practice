package firstProj;

public class PolymOverloading {

	public static void main(String[] args) {
		Compute compute = new Compute();
		int sum1 = compute.calculate(10, 35);
		int sum2 = compute.calculate(10, 45, 38);
		double sum3 = compute.calculate(21.3, 3.0);
		System.out.println("First method:" + sum1);
		System.out.println("Second method:" + sum2);
		System.out.println("Third method:" + sum3);	
		}
}
class Compute{
	public int calculate(int a , int b) {
		return a+b;
	}
	public int calculate(int a, int b, int c) {
		return a+b+c;
	}
	public double calculate(double a, double b) {
		return a/b;
	}
}