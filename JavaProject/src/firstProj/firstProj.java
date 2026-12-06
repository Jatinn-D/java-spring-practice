package firstProj;

public class firstProj {
	static int Add(int a, int b) {
		return a + b;
	}

	static int Sub(int a, int b) {
		return a - b;
	}

	static int Div(int a, int b) {
		return a / b;
	}

	static int Mul(int a, int b) {
		return a * b;
	}

	public static void main(String[] args) {
		System.out.println(Add(5, 8));
		System.out.println(Sub(5, 8));
		System.out.println(Div(5, 8));
		System.out.println(Mul(5, 8));

	}
}