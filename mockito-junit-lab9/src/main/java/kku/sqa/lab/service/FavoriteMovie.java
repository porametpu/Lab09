//663380606-7 poramet puttongsri


package kku.sqa.lab.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

import kku.sqa.lab.api.MovieService;

public class FavoriteMovie {
	
	private MovieService movieservice;
	
	public FavoriteMovie(MovieService movieservice) {
		super();
		this.movieservice = movieservice;
	}
	
	public List<String> getMovies(String movie, String genre) {
        List<String> all = movieservice.getMovie(movie);

        final String target = genre.toLowerCase(Locale.ROOT);

        return all.stream()
                  .filter(s -> {
                      String[] parts = s.split("\\|");
                      return parts.length == 2 &&
                             parts[1].trim().toLowerCase(Locale.ROOT).equals(target);
                  })
                  .map(s -> s.split("\\|")[0].trim())
                  .collect(Collectors.toList());
    }

}
