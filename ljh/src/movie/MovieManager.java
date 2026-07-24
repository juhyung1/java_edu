package movie;


/**
 * 영화리스트를 배열로 관리하는 클래스
 * 
 * @author
 *
 */
public class MovieManager {

	private MovieManager() { // 외부에서 생성하지 못하도록 private로 변경

	}

	private static MovieManager manager = new MovieManager();

	public static MovieManager getManager() {
		return manager;
	}

	private final int MAX_SIZE = 100;
	private Movie[] movieList = new Movie[MAX_SIZE];
	int size = 0;


	// CRUD(Create, Read, Update, Delete)
	public void add(Movie movie) {
		if(size < movieList.length) {
			movieList[size++] = movie;

		}

	}

	public Movie[] getList() {

		Movie[] mov = new Movie[size];
		for(int i = 0; i < size; i++) {
			mov[i] = movieList[i];
		}
		return mov;
	}

	public Movie[] searchByTitle(String title) {
		int count = 0;
		for(int i = 0; i < this.size; i++) {
			if(movieList[i].getTitle().contains(title))
			count++;
		}

		Movie[] mov = new Movie[count];
		int idx = 0;
		for(int i = 0; i < this.size; i++) {
			if(movieList[i].getTitle().contains(title))
			mov[idx++] = movieList[i];
		}
		return mov;

	}

}
