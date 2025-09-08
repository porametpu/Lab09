//663380606-7 poramet puttongsri


package kku.sqa.lab.service;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import kku.sqa.lab.api.MovieService;
import kku.sqa.lab.data.stub.MovieServiceStub;

class MovieServiceTest {
	
		@Test
		void test() {
			MovieService movieservice = new MovieServiceStub();
			FavoriteMovie favoritemovie = new FavoriteMovie(movieservice);
			
			List<String> movielist = favoritemovie.getMovies("KK","Action");
			
			assertEquals(2, movielist.size());
		}
}

