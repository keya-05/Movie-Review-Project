package chaudhary.keya.Project1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController// this class is a REST API Controller
@RequestMapping("/api/v1/movies")//request another url
@CrossOrigin//the backend and frontend are running on different addresses, so to stop the CORS rule.
public class MovieController {

    @Autowired
    private MovieService movieService;
    @GetMapping// to create a get method
    public ResponseEntity<List<Movie>> getAllMovies() {
        return new ResponseEntity<List<Movie>>(movieService.allMovies(),HttpStatus.OK);
    }

    @GetMapping("/{imdbId}")
    public ResponseEntity<Optional<Movie>> getSingleMovie(@PathVariable String imdbId) {
        return new ResponseEntity<Optional<Movie>>(movieService.singleMovie(imdbId),HttpStatus.OK);
    }


}
