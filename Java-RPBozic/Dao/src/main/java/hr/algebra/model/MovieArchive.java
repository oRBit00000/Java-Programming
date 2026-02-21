/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hr.algebra.model;

import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementWrapper;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author dnlbe
 */
@XmlRootElement(name = "moviearchive") //you are the root and access the fields
@XmlAccessorType(XmlAccessType.FIELD) //we put this into movie and director
public class MovieArchive {
    //we also add this part there and swap the element names
    @XmlElementWrapper
    @XmlElement(name = "movie") //wrapper for movie <movie></movie>
    private List<MovieArticle> movies;
    
    //for jaxb
    public MovieArchive() {
    }

    public MovieArchive(List<MovieArticle> movies) {
        this.movies = movies;
    }

    public List<MovieArticle> getMovies() {
        return movies;
    }

}
