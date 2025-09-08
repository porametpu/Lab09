//663380606-7 poramet puttongsri

package kku.sqa.lab.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;

import kku.sqa.lab.api.MovieService;

class MovieServiceMockitoTest {

	@Test
	void testMockito() {
		MovieService movieservice = mock(MovieService.class);
		List<String> movielist = Arrays.asList("The Notebook|Drama", "The Conjuring|Horror", "A Walk to Remember|Romance","Inception|Action","Dune|Action");
		
		when(movieservice.getMovie("KK")).thenReturn(movielist);
		
		FavoriteMovie favoritemovie = new FavoriteMovie(movieservice);
		List<String> actionmovielist = favoritemovie.getMovies("KK", "Action");
		
		assertEquals(2, actionmovielist.size());
		
	}

}