package com.sushmitha.spotify_wrapped.service;

import com.sushmitha.spotify_wrapped.entity.Artist;
import com.sushmitha.spotify_wrapped.repository.ArtistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArtistService {

    @Autowired
    private ArtistRepository artistRepository;

    public List<Artist> getAllArtists() {
        return artistRepository.findAll();
    }
    public Artist getArtistById(String id) {
        return artistRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Artist not found"));
    }

    public Artist saveArtist(Artist artist) {
        return artistRepository.save(artist);
    }
    public Artist updateArtist(String id, Artist updatedArtist) {

        Artist existingArtist = artistRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Artist not found"));

        existingArtist.setArtistName(updatedArtist.getArtistName());
        existingArtist.setPrimaryGenre(updatedArtist.getPrimaryGenre());
        existingArtist.setArtistCountry(updatedArtist.getArtistCountry());

        return artistRepository.save(existingArtist);
    }
    public void deleteArtist(String id) {

        Artist existingArtist = artistRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Artist not found"));

        artistRepository.delete(existingArtist);
    }
    public List<Artist> getAllArtistsSorted() {
        return artistRepository.findAllArtistsSorted();
    }
}
