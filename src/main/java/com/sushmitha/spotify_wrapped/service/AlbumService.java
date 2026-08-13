package com.sushmitha.spotify_wrapped.service;

import com.sushmitha.spotify_wrapped.entity.Album;
import com.sushmitha.spotify_wrapped.repository.AlbumRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlbumService {

    @Autowired
    private AlbumRepository albumRepository;

    public List<Album> getAllAlbums() {
        return albumRepository.findAll();
    }
    public Album getAlbumById(String id) {
        return albumRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Album not found"));
    }

    public Album saveAlbum(Album album) {
        return albumRepository.save(album);
    }
    public Album updateAlbum(String id, Album updatedAlbum) {

        Album existingAlbum = albumRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Album not found"));

        existingAlbum.setAlbumName(updatedAlbum.getAlbumName());
        existingAlbum.setArtistId(updatedAlbum.getArtistId());
        existingAlbum.setReleaseYear(updatedAlbum.getReleaseYear());

        return albumRepository.save(existingAlbum);
    }

    public void deleteAlbum(String id) {

        Album existingAlbum = albumRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Album not found"));

        albumRepository.delete(existingAlbum);
    }
    public List<Album> getLatestAlbums() {
        return albumRepository.findLatestAlbums();
    }

    public List<Album> getAlbumsByArtist(String artistId) {
        return albumRepository.findAlbumsByArtist(artistId);
    }
}
