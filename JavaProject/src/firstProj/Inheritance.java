package firstProj;

public class Inheritance {

	public static void main(String[] args) {
		CartoonMovies cartoonmovies = new CartoonMovies();
		cartoonmovies.showMovie();
	}

}

class Movies{
	String name;
	String genre;
	int runTime;
	double ratings;
	int releaseYear;
	
	public void showMovie() {
		System.out.println("List of Movies!");
		
	}
}

class CartoonMovies extends Movies{
	boolean is3DMovie;
	
	public void showPostCreditVideos() {
		System.out.println("Post Credit Video:");
	}
}

class Anime extends CartoonMovies{
	
}