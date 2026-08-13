package com.sushmitha.spotify_wrapped.repository;

import com.sushmitha.spotify_wrapped.entity.Track;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import org.springframework.data.jpa.repository.Query;

public interface TrackRepository extends JpaRepository<Track, String> {
    @Query("SELECT t FROM Track t WHERE t.genre = :genre")
    List<Track> findTracksByGenre(String genre);

    @Query("SELECT t FROM Track t ORDER BY t.durationMinutes DESC")
    List<Track> findLongestTracks();
}
