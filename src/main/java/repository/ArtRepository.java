package repository;

import model.Artwork;

import java.util.List;

public interface ArtRepository {
    void addArtWork(Artwork artwork);

    List<Artwork> artWorkList();
    Artwork artworkById(Long id);
    List<Artwork> artworkByArtistName(String artist);

    void updateArtistWork(Long id, double price, String artist);

    void deleteArtwork(Long id);

}


// Create: Add a new artwork with title, artist, creation year, and price.
//2. Read: o Display all artworks.
// o Search for an artwork by id.
// o Search for artworks by artist name (using LIKE).
//3. Update: Modify the price or change the artist of an artwork.
//4. Delete: Delete an artwork by id.