package firstProj;

public class Overriding {

	public static void main(String[] args) {
		
		IndoorSports isports = new IndoorSports();
		isports.cheer();
		
		Sports sports = new Sports();
		sports.cheer();
		
	}

}

class Sports{
	int teamSize;
	int points;
	
	public void cheer() {
		System.out.println("This message will be printed");
		
	}
}

class IndoorSports extends Sports{
	String venue;
	
	public void cheer() {
		System.out.println("I say this will get printed");
	}
}