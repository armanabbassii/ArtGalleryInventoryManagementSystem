package service;

import model.Artwork;

import java.util.List;

public interface ArtService {

    void addArtWork(Artwork artwork);

    List<Artwork> artWorkList();
    Artwork artworkById(Long id);
    List<Artwork> artworkByArtistName(String artist);

    void updateArtistWork(Long id, double price, String artist);

    void deleteArtwork(Long id);


}


//Find all artworks created after 2000 with a price less than 5,000 USD.
// Calculate the average price of all artworks.
// Retrieve the top 3 most expensive artworks and print their title and artist.