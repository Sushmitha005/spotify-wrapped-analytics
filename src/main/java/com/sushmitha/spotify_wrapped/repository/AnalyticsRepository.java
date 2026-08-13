package com.sushmitha.spotify_wrapped.repository;

import com.sushmitha.spotify_wrapped.entity.ListeningHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AnalyticsRepository extends JpaRepository<ListeningHistory, Long> {

    @Query("""
SELECT a.artistName, COUNT(l)
FROM ListeningHistory l
JOIN Track t ON l.trackId = t.trackId
JOIN Artist a ON t.artistId = a.artistId
GROUP BY a.artistName
ORDER BY COUNT(l) DESC
""")
    List<Object[]> getTopArtists();

    @Query("""
           SELECT t.trackName, COUNT(l)
           FROM ListeningHistory l
           JOIN Track t ON l.trackId = t.trackId
           GROUP BY t.trackName
           ORDER BY COUNT(l) DESC
           """)
    List<Object[]> getTopTracks();
    @Query("""
SELECT t.genre, COUNT(l)
FROM ListeningHistory l
JOIN Track t ON l.trackId = t.trackId
GROUP BY t.genre
ORDER BY COUNT(l) DESC
""")
    List<Object[]> getTopGenres();
    @Query("""
SELECT l.deviceType, COUNT(l)
FROM ListeningHistory l
GROUP BY l.deviceType
ORDER BY COUNT(l) DESC
""")
    List<Object[]> getDeviceUsage();
    @Query("""
SELECT u.subscriptionType, COUNT(u)
FROM UsersActivity u
GROUP BY u.subscriptionType
ORDER BY COUNT(u) DESC
""")
    List<Object[]> getSubscriptions();
    @Query("""
SELECT u.userName, COUNT(l)
FROM ListeningHistory l
JOIN UsersActivity u
ON l.userId = u.userId
GROUP BY u.userName
ORDER BY COUNT(l) DESC
""")
    List<Object[]> getTopUsers();
    @Query("""
SELECT SUM(t.durationMinutes)/60.0
FROM ListeningHistory l
JOIN Track t
ON l.trackId = t.trackId
""")
    Double getListeningHours();
    @Query("""
       SELECT COUNT(l)
       FROM ListeningHistory l
       """)
    Long getListeningRecords();
}

