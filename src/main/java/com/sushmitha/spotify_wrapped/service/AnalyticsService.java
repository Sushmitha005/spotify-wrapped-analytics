package com.sushmitha.spotify_wrapped.service;

import com.sushmitha.spotify_wrapped.repository.AnalyticsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.sushmitha.spotify_wrapped.dto.ListeningHoursDTO;

import java.util.List;

@Service
public class AnalyticsService {

    @Autowired
    private AnalyticsRepository analyticsRepository;

    public List<Object[]> getTopArtists() {
        return analyticsRepository.getTopArtists();
    }

    public List<Object[]> getTopTracks() {
        return analyticsRepository.getTopTracks();
    }
    public List<Object[]> getTopGenres() {
        return analyticsRepository.getTopGenres();
    }
    public List<Object[]> getDeviceUsage() {
        return analyticsRepository.getDeviceUsage();
    }
    public List<Object[]> getSubscriptions() {
        return analyticsRepository.getSubscriptions();
    }
    public List<Object[]> getTopUsers() {
        return analyticsRepository.getTopUsers();
    }
    public ListeningHoursDTO getListeningHours() {

        Double hours = analyticsRepository.getListeningHours();

        return new ListeningHoursDTO(hours);
    }
    public Long getListeningRecords() {
        return analyticsRepository.getListeningRecords();
    }
}
