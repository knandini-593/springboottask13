
package com.example.demo.Controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/movies")
public class MovieController {

    List<Movie> movies = new ArrayList<>();

    public MovieController() {
        movies.add(new Movie(1, "Bahubali", "Rajamouli", "Action", 9.0));
        movies.add(new Movie(2, "Jersey", "Gowtam", "Drama", 8.5));
        movies.add(new Movie(3, "RRR", "Rajamouli", "Action", 9.5));
    }

    // Display all movies
    @GetMapping
    public List<Movie> getAllMovies() {
        return movies;
    }

    // Search movie by ID
    @GetMapping("/{id}")
    public Movie getMovieById(@PathVariable int id) {
        for (Movie m : movies) {
            if (m.getId() == id) {
                return m;
            }
        }
        return null;
    }

    // Search movies by genre
    @GetMapping("/search")
    public List<Movie> searchByGenre(@RequestParam String genre) {
        List<Movie> result = new ArrayList<>();
        for (Movie m : movies) {
            if (m.getGenre().equalsIgnoreCase(genre)) {
                result.add(m);
            }
        }
        return result;
    }

    // Add a movie
    @PostMapping
    public String addMovie(@RequestBody Movie movie) {
        movies.add(movie);
        return "Movie added successfully";
    }

    // Update movie details
    @PutMapping("/{id}")
    public String updateMovie(@PathVariable int id, @RequestBody Movie newMovie) {
        for (Movie m : movies) {
            if (m.getId() == id) {
                m.setName(newMovie.getName());
                m.setDirector(newMovie.getDirector());
                m.setGenre(newMovie.getGenre());
                m.setRating(newMovie.getRating());
                return "Movie updated successfully";
            }
        }
        return "Movie not found";
    }

    // Delete a movie
    @DeleteMapping("/{id}")
    public String deleteMovie(@PathVariable int id) {
        boolean removed = movies.removeIf(m -> m.getId() == id);
        return removed ? "Movie deleted successfully" : "Movie not found";
    }
}