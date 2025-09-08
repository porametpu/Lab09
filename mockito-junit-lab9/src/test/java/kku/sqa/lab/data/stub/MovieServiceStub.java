//663380606-7 poramet puttongsri


package kku.sqa.lab.data.stub;
import java.util.Arrays;
import java.util.List;
import kku.sqa.lab.api.MovieService;

public class MovieServiceStub implements MovieService {
	@Override
	public List<String> getMovie(String movie) {
		return Arrays.asList("The Notebook|Drama", "The Conjuring|Horror", "A Walk to Remember|Romance","Inception|Action","Dune|Action" );
	}
}
