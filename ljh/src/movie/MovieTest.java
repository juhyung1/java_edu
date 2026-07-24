package movie;



public class MovieTest {

	public static void main(String[] args) {
		Movie movie1 = new Movie();

		movie1.setId(1);
		movie1.setTitle("범죄도시");
		movie1.setDirector("마동석");
		movie1.setGenre("범죄");
		movie1.setRunningtime(121);

		// Movie movie2 = new Movie(2, "범죄도시2", "마동석", "범죄", 106);
		Movie movie3 = new Movie(3, "기생충", "봉준호", "드라마", 131);

		System.out.println("-------------------영화목록---------------");
		System.out.println(movie1);
		System.out.println(movie3);

		MovieManager mm = MovieManager.getManager();

		mm.add(movie1);
		mm.add(movie3);

		System.out.println("--------------MovieManager 객체 생성 -------------");
		Movie[] movieList = mm.getList();
		for(Movie m : movieList)
		System.out.println(m);

		System.out.println("-----------searchByTitle (생이 들어가는 모델)-------");
		Movie[] searchList = mm.searchByTitle("생");
		for(Movie m : searchList)
		System.out.println(m);
	}
}
