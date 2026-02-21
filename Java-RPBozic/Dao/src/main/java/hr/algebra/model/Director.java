/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hr.algebra.model;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;

/**
 *
 * @author dnlbe
 */
// we must specify to marshaller/unmarshaller to read/write regarding fields
@XmlAccessorType(XmlAccessType.FIELD)
public class Director implements Comparable<Director>{ // we will use TreeSet<Director> - Comparable to avoid duplicates
    
    // we must put an attribute here, because of the comparable
    @XmlAttribute
    private String id;
    @XmlElement(name = "firstname")
    private String firstName;
    @XmlElement(name = "lastname")
    private String lastName;

    // we must hava a default constructor for JAXB
    public Director() {
    }
    
    public Director(String jmbag, String firstName, String lastName) {
        this.id = jmbag;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    @Override
    public String toString() {
        return id + " - " + firstName + " " + lastName;
    }

    @Override
    public int compareTo(Director o) {
        return id.compareTo(o.id);
    }
    
}
