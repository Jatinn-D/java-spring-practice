package firstProj;

public class Encapsulation {
	
	public static void main(String[] args) {
		Gamer gamer = new Gamer();
		gamer.greetings();
		gamer.setRank("Titan");
		System.out.println(gamer.getRank());
		
	}

}

class Gamer {
	
	String gamerTag;
	
	int winRate;
	
	String rank = "Conquerer";
	
	public void greetings() {
		System.out.println("Welcome back chief!!");
	}
	
	public String getRank() {
		return rank;
	}
	
	public void setRank(String rankInput) {
		rank = rankInput;
		
	}
	
}
