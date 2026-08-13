package com.sushmitha.spotify_wrapped.service;

import com.sushmitha.spotify_wrapped.entity.ListeningHistory;
import com.sushmitha.spotify_wrapped.repository.ListeningHistoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListeningHistoryService {

    @Autowired
    private ListeningHistoryRepository listeningHistoryRepository;

    public List<ListeningHistory> getAllListeningHistory() {
        return listeningHistoryRepository.findAll();
    }
    public ListeningHistory getListeningHistoryById(Long id) {
        return listeningHistoryRepository.findById(id).orElse(null);
    }

    public ListeningHistory saveListeningHistory(ListeningHistory history) {
        return listeningHistoryRepository.save(history);
    }
    public ListeningHistory updateListeningHistory(
            Long id,
            ListeningHistory updatedHistory) {

        ListeningHistory existingHistory =
                listeningHistoryRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Listening History not found"));

        existingHistory.setUserId(updatedHistory.getUserId());
        existingHistory.setTrackId(updatedHistory.getTrackId());
        existingHistory.setPlayTimestamp(updatedHistory.getPlayTimestamp());
        existingHistory.setDeviceType(updatedHistory.getDeviceType());

        return listeningHistoryRepository.save(existingHistory);
    }

    public void deleteListeningHistory(Long id) {

        ListeningHistory existingHistory =
                listeningHistoryRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Listening History not found"));

        listeningHistoryRepository.delete(existingHistory);
    }
    public List<ListeningHistory> getByDeviceType(String device) {
        return listeningHistoryRepository.findByDeviceType(device);
    }

    public List<ListeningHistory> getRecentHistory() {
        return listeningHistoryRepository.findRecentHistory();
    }
}
