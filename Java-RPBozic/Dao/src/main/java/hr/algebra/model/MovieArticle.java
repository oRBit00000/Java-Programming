/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hr.algebra.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Set;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementWrapper;
import javax.xml.bind.annotation.XmlType;
import javax.xml.bind.annotation.adapters.XmlJavaTypeAdapter;


/**
 *
 * @author dnlbe
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(propOrder = {"title", "genre", "publishedDate", "directors"})
public class MovieArticle {

    public static DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_DATE;
    
    @XmlElementWrapper
    @XmlElement(name = "director")
    private Set<Director> directors;
    private String title;
    @XmlElement(name = "genre")
    private Genre genre;  
    
    @XmlJavaTypeAdapter(AddedDateAdapter.class)
    @XmlElement(name = "publisheddate")
    private LocalDate publishedDate;
    
    //for the jaxb
    public MovieArticle() {
    }
    
    public MovieArticle(Set<Director> directors, String title, Genre genre, LocalDate publishedDate) {
        this.directors = directors;
        this.title = title;
        this.genre = genre;
        this.publishedDate = publishedDate;
    }

    public Set<Director> getDirectors() {
        return directors;
    }

    @Override
    public String toString() {
        return title;
    }
    
}
