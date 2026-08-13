package com.sushmitha.spotify_wrapped.repository;

import com.sushmitha.spotify_wrapped.entity.Album;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AlbumRepository extends JpaRepository<Album, String> {
    @Query("SELECT a FROM Album a ORDER BY a.releaseYear DESC")
    List<Album> findLatestAlbums();

    @Query("SELECT a FROM Album a WHERE a.artistId = :artistId")
    List<Album> findAlbumsByArtist(String artistId);
}
