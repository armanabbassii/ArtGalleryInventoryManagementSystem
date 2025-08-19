package model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import javax.swing.*;

@Entity
public class Artwork {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)

    private Long id;
    private String title;
    private String artist;
    private int creationYear;
    private double price;

    public Artwork(String title, int creationYear, String artist, double price) {
        this.title = title;
        this.creationYear = creationYear;
        this.artist = artist;
        this.price = price;
    }

    public Artwork() {

    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getCreationYear() {
        return creationYear;
    }

    public void setCreationYear(int creationYear) {
        this.creationYear = creationYear;
    }

    @Override
    public String toString() {
        return "Artwork{" +
                "artist='" + artist + '\'' +
                ", id=" + id +
                ", title='" + title + '\'' +
                ", creationYear=" + creationYear +
                ", price=" + price +
                '}';
    }
}
