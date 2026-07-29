package ws_07_2;

public class MovieManagerImpl implements IMovieManager{
	
	private MovieManagerImpl() {

	}

	private static IMovieManager instance;

	private final int MAX_SIZE = 100;
	private Movie[] movieList = new Movie[MAX_SIZE];
	int size = 0;


	// CRUD
	public static IMovieManager getInstance() {
		if(instance == null) {
			instance = new MovieManagerImpl();
		}
		return instance;
	}
	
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

	public Movie[] getMovies() {
		int count = 0;
		for(int i = 0; i < size; i++) {
			if(!(movieList[i] instanceof SeriesMovie)) count++;
		}
		Movie[] mov = new Movie[count];
		int idx = 0;
		for(int i = 0; i < size; i++) {
			if(!(movieList[i] instanceof SeriesMovie)) {
				mov[idx++] = movieList[i];
			}
		}
		return mov;
	}

	public SeriesMovie[] getSeriesMovies() {
	    int count = 0;
	    for (int i = 0; i < size; i++) {
	        if (movieList[i] instanceof SeriesMovie) count++;
	    }
	    SeriesMovie[] semov = new SeriesMovie[count];
	    int idx = 0;
	    for (int i = 0; i < size; i++) {
	        if (movieList[i] instanceof SeriesMovie) {
	            semov[idx++] = (SeriesMovie) movieList[i];
	        }
	    }
	    return semov;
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

	public double getRunningTimeAvg() {
		if (size == 0) return 0.0;
		
		
		int total = 0;
		for(int i = 0; i < size; i++) {
			total += movieList[i].getRunningTime();
		}
		return (double) total / size;
		
	}



}
