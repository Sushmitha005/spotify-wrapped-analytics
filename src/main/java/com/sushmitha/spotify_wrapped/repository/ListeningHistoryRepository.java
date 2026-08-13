package com.sushmitha.spotify_wrapped.repository;

import com.sushmitha.spotify_wrapped.entity.ListeningHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ListeningHistoryRepository extends JpaRepository<ListeningHistory, Long> {
    @Query("SELECT l FROM ListeningHistory l WHERE l.deviceType = :device")
    List<ListeningHistory> findByDeviceType(String device);

    @Query("SELECT l FROM ListeningHistory l ORDER BY l.playTimestamp DESC")
    List<ListeningHistory> findRecentHistory();
}
