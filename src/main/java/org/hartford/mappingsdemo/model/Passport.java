package org.hartford.mappingsdemo.model;

import jakarta.persistence.*;

import java.sql.Date;

@Entity
public class Passport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String passportNumber;
    private Date releaseDate;
    private Date expiryDate;

    @OneToOne(cascade = CascadeType.ALL)
    private Person person;
    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }

    public Passport(String passportNumber, Date releaseDate, Date expiryDate) {
        this.passportNumber = passportNumber;
        this.releaseDate = releaseDate;
        this.expiryDate = expiryDate;
    }

    public Passport() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPassportNumber() {
        return passportNumber;
    }

    public void setPassportNumber(String passportNumber) {
        this.passportNumber = passportNumber;
    }

    public Date getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(Date releaseDate) {
        this.releaseDate = releaseDate;
    }

    public Date getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(Date expiryDate) {
        this.expiryDate = expiryDate;
    }

    @Override
    public String toString() {
        return "Passport{" +
                "id=" + id +
                ", passportNumber='" + passportNumber + '\'' +
                ", releaseDate=" + releaseDate +
                ", expiryDate=" + expiryDate +
                '}';
    }
}
