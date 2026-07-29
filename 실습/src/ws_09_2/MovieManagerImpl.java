package ws_09_2;

import java.util.ArrayList;
import java.util.List;

public class MovieManagerImpl implements IMovieManager{
	
	private MovieManagerImpl() {

	}

	private static IMovieManager instance;

//	private final int MAX_SIZE = 100;
	private List<Movie> movieList = new ArrayList<>();
	int size = 0;


	// CRUD
	public static IMovieManager getInstance() {
		if(instance == null) {
			instance = new MovieManagerImpl();
		}
		return instance;
	}
	
	public void add(Movie movie) {
//		if(size < movieList.length) {
//			movieList[size++] = movie;
//		}
		movieList.add(movie);
	}

	public Movie[] getList() {
//		Movie[] mov = new Movie[size];
//		for(int i = 0; i < size; i++) {
//			mov[i] = movieList[i];
//		}
//		return mov;
		return movieList.toArray(new Movie[0]);
	}

	public Movie[] getMovies() {
//		int count = 0;
//		for(int i = 0; i < size; i++) {
//			if(!(movieList[i] instanceof SeriesMovie)) count++;
//		}
//		Movie[] mov = new Movie[count];
//		int idx = 0;
//		for(int i = 0; i < size; i++) {
//			if(!(movieList[i] instanceof SeriesMovie)) {
//				mov[idx++] = movieList[i];
//			}
//		}
//		return mov;
		List<Movie> mov = new ArrayList<>();
		for(Movie movie : movieList) {
			if(!(movie instanceof SeriesMovie)) {
				mov.add(movie);
			}
		}
		return mov.toArray(new Movie[0]);
		
	}

	public SeriesMovie[] getSeriesMovies() {
//	    int count = 0;
//	    for (int i = 0; i < size; i++) {
//	        if (movieList[i] instanceof SeriesMovie) count++;
//	    }
//	    SeriesMovie[] semov = new SeriesMovie[count];
//	    int idx = 0;
//	    for (int i = 0; i < size; i++) {
//	        if (movieList[i] instanceof SeriesMovie) {
//	            semov[idx++] = (SeriesMovie) movieList[i];
//	        }
//	    }
//	    return semov;
		List<SeriesMovie> mov = new ArrayList<>();
		for(Movie movie : movieList) {
			if(movie instanceof SeriesMovie) {
				mov.add((SeriesMovie) movie);
			}
		}
		return mov.toArray(new SeriesMovie[0]);
		
	}

	public Movie[] searchByTitle(String title) throws TitleNotFoundException {
//		int count = 0;
//		for(int i = 0; i < this.size; i++) {
//			if(movieList[i].getTitle().contains(title))
//				count++;
//		}
//		Movie[] mov = new Movie[count];
//		int idx = 0;
//		for(int i = 0; i < this.size; i++) {
//			if(movieList[i].getTitle().contains(title)) 
//				mov[idx++] = movieList[i];
//		}
//		return mov;
		List<Movie> movie = new ArrayList<>();
		for(Movie mov : movieList) {
			if(mov.getTitle().contains(title)) {
				movie.add(mov);
			}
		}
		if(movie.isEmpty()) {
			throw new TitleNotFoundException(title);
		}
		return movie.toArray(new Movie[0]);
	}

	public double getRunningTimeAvg() {
//		if (size == 0) return 0.0;		
//		
//		int total = 0;
//		for(int i = 0; i < size; i++) {
//			total += movieList[i].getRunningTime();
//		}
//		return (double) total / size;
		
		if(movieList.isEmpty()) {
			return 0.0;
		}
		
		int total = 0;
		for(Movie m : movieList) {
			total += m.getRunningTime();
		}
		return (double) total / movieList.size();		
		
	}
}
