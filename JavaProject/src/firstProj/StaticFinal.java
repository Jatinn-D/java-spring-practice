package firstProj;

public class StaticFinal {

	public static void main(String[] args) {
		final int USdol;
		USdol = 20;
		StaticDemo dolToRup = new StaticDemo();
		int rupp = dolToRup.dollarToRuppee(USdol);
		System.out.println(rupp);
		System.out.println(StaticDemo.dollarToRuppee(USdol));
	}

}

class StaticDemo{
	public static int dollarToRuppee(int dollar) {
		return dollar*96;
	}
}