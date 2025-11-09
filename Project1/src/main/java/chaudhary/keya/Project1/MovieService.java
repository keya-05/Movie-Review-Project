package chaudhary.keya.Project1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

//business logic- all the services needed
@Service
public class MovieService {//DB access methods
    //reference of teh repo
    @Autowired//it will let the framework know to instantiate
    //MovieRepository class for us
    private MovieRepository movieRepository;
    public List<Movie> allMovies() {
        return movieRepository.findAll();
    }

    public Optional<Movie> singleMovie(String imdbId) {
        return movieRepository.findMovieByImdbId(imdbId);
    }
}
