package ljh;

public class MovieTest {

	public static void main(String[] args) {
		Movie m1 = new Movie();

		m1.id = 123;
		m1.title = "기생충";
		m1.director = "봉준호";
		m1.genre = "드라마";
		m1.runningTime = 131;


		System.out.println(m1.id + " " + m1.title + " " + m1.director + " " + m1.genre + " " + m1.runningTime);

	}

}
