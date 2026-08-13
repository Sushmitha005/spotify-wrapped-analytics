package com.sushmitha.spotify_wrapped.repository;

import com.sushmitha.spotify_wrapped.entity.Artist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface ArtistRepository extends JpaRepository<Artist, String> {
    @Query("SELECT a FROM Artist a ORDER BY a.artistName")
    List<Artist> findAllArtistsSorted();
}
