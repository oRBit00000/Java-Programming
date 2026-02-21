/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hr.algebra.dal;

import hr.algebra.model.Movie;
import hr.algebra.model.User;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author daniel.bele
 */
public interface Repository {

    int createMovie(Movie movie) throws Exception;

    void createMovies(List<Movie> movies) throws Exception;

    void updateMovie(int id, Movie data) throws Exception;

    void deleteMovie(int id) throws Exception;

    void deleteAllMovies() throws Exception;
//Optional to not get a null pointer
    Optional<Movie> selectMovie(int id) throws Exception;

    List<Movie> selectMovie() throws Exception;
    
    
        // User authentication methods
    int registerUser(User user) throws Exception;

    Optional<User> selectUser(String username) throws Exception;

    Optional<User> loginUser(String username, String password) throws Exception;

    boolean usernameExists(String username) throws Exception;

}
