package chaudhary.keya.Project1;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;

import java.util.List;

@Document(collection="movies")// this class represents each document in the movies collection.
@Data//comes from Lombok-takes care of getters, setters
@AllArgsConstructor//annotation for creating the constructors for all the private fields
@NoArgsConstructor//takes no parameters?
public class Movie {

    @Id //this property is the unique identifier for each movie.
    private ObjectId id;
    private String imdbId;
    private String title;
    private String releaseDate;
    private String trailerLink;
    private List<String> genre;
    private String poster;
    private List<String> backdrops;
    @DocumentReference//the db restore only the ids of only th review, and the reviews
    //  will be in a seperate collection
    private List<Review> reviewIds;
}
