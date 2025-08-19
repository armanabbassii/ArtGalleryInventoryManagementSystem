package repository.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.criteria.Order;
import model.Artwork;
import repository.ArtRepository;

import java.util.List;

public class ArtRepositoryImpl implements ArtRepository {
    EntityManagerFactory emf = Persistence.createEntityManagerFactory("postgresql-pu");

    public void addArtWork(Artwork artwork) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(artwork);
        em.getTransaction().commit();
        em.close();
    }

    public void updateArtistWork(Long id, double price, String artist) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Artwork artwork = em.find(Artwork.class, id);
        artwork.setArtist(artist);
        artwork.setPrice(price);
        em.merge(artist);
        em.getTransaction().commit();
        em.close();
    }

    public void deleteArtwork(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Artwork artwork = em.find(Artwork.class, id);
            em.remove(artwork);
            em.getTransaction().commit();
        } finally {
            em.close();

        }
    }

    public List<Artwork> artWorkList() {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery("Select o From Artwork o",Artwork.class)
                    .getResultList();
        } catch (RuntimeException e) {
            throw new RuntimeException("Error all artwork", e);
        }
    }

    public Artwork artworkById(Long id){
        EntityManager em = emf.createEntityManager();
        try{
            return em.find(Artwork.class, id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
            em.close();
        }
    }

    public List<Artwork> artworkByArtistName(String artist){
        EntityManager em = emf.createEntityManager();
        try{
            return em.createQuery("Select o from Artwork o where o.artist Like :name", Artwork.class)
                    .setParameter("name", "%" + artist + "%")
                    .getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
            em.close();
        }
    }
}
