package service.impl;

import model.Artwork;
import repository.ArtRepository;

import java.util.List;

public class ArtServiceImpl implements ArtRepository {
private final ArtRepository artRepository;

    public ArtServiceImpl(ArtRepository artRepository) {
        this.artRepository = artRepository;
    }

    @Override
    public void addArtWork(Artwork artwork) {
        System.out.println("\n=====addArtWork=====");
        artRepository.addArtWork(artwork);
        System.out.println("ArtWork added successfully");
    }

    @Override
    public List<Artwork> artWorkList() {
        System.out.println("\n=====artWork List=====");
        try{
            return artRepository.artWorkList();
        } catch (RuntimeException e) {
            throw new RuntimeException("Error all artWork", e);
        }
    }

    @Override
    public Artwork artworkById(Long id) {
        System.out.println("\n=====artwork By Id=====");
        return artRepository.artworkById(id);
    }

    @Override
    public List<Artwork> artworkByArtistName(String artist) {
        System.out.println("\n=====artwork By ArtistName=====");
        return artRepository.artworkByArtistName(artist);
    }

    @Override
    public void updateArtistWork(Long id, double price, String artist) {
        System.out.println("\n=====Update ArtWork=====");
        artRepository.updateArtistWork(id, price, artist);
    }

    @Override
    public void deleteArtwork(Long id) {
        System.out.println("\n=====delete ArtWork=====");
        artRepository.deleteArtwork(id);
    }
}
