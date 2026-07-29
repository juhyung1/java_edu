package ws_09_2;

public class MovieTest {

	public static void main(String[] args) {
		
		IMovieManager manager = MovieManagerImpl.getInstance();
		
		manager.add(new Movie(1, "인터스텔라", "크리스토퍼 놀란", "SF", 169));
		manager.add(new Movie(2, "기생충", "봉준호", "드라마", 132));
		manager.add(new Movie(3, "라라랜드", "데이미언 셔젤", "뮤지컬", 128));
		
		manager.add(new SeriesMovie(4, "어벤져스", "안소니 루소", "액션", 181, 4, "Endgame"));
		manager.add(new SeriesMovie(5, "해리포터", "크리스 콜럼버스", "판타지", 152, 1, "Sorcerer's Stone"));
		
		System.out.println("************** 전체 영화 목록 **************");
		for(Movie m : manager.getList()) {
			System.out.println(m);
		}
		
		System.out.println("\n************** 일반 영화 목록 **************");
		for(Movie m : manager.getMovies()) {
			System.out.println(m);
		}
		
		System.out.println("\n************** 시리즈 영화 목록 **************");
		for(SeriesMovie sm : manager.getSeriesMovies()) {
			System.out.println(sm);
		}
		
		System.out.println("\n************** 제목에 '해리' 포함 검색 **************");
//		for(Movie m : manager.searchByTitle("해리")) {
//			System.out.println(m);
//		}
		try {
			for(Movie m : manager.searchByTitle("해리")) {
				System.out.println(m);
			}			
		}catch (TitleNotFoundException e) {
			System.out.println(e.getMessage());			
		}
		
		System.out.println("\n************** 제목에 '하루' 포함 검색 **************");
		try {
			for(Movie m : manager.searchByTitle("하루")) {
				System.out.println(m);
			}			
		}catch (TitleNotFoundException e) {
			System.out.println(e.getMessage());			
		}
		
		System.out.println("\n************** 평균 상영 시간 **************");
		System.out.println(manager.getRunningTimeAvg());
	}

}
