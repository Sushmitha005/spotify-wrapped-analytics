package com.sushmitha.spotify_wrapped.controller;

import com.sushmitha.spotify_wrapped.service.AnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.sushmitha.spotify_wrapped.dto.ListeningHoursDTO;

import java.util.List;

@RestController
@RequestMapping("/analytics")
public class AnalyticsController {

    @Autowired
    private AnalyticsService analyticsService;

    @GetMapping("/top-artists")
    public List<Object[]> getTopArtists() {
        return analyticsService.getTopArtists();
    }

    @GetMapping("/top-tracks")
    public List<Object[]> getTopTracks() {
        return analyticsService.getTopTracks();
    }
    @GetMapping("/top-genres")
    public List<Object[]> getTopGenres() {
        return analyticsService.getTopGenres();
    }
    @GetMapping("/device-usage")
    public List<Object[]> getDeviceUsage() {
        return analyticsService.getDeviceUsage();
    }
    @GetMapping("/subscriptions")
    public List<Object[]> getSubscriptions() {
        return analyticsService.getSubscriptions();
    }
    @GetMapping("/top-users")
    public List<Object[]> getTopUsers() {
        return analyticsService.getTopUsers();
    }
    @GetMapping("/listening-hours")
    public ListeningHoursDTO getListeningHours() {
        return analyticsService.getListeningHours();
    }
    @GetMapping("/listening-records")
    public Long getListeningRecords() {
        return analyticsService.getListeningRecords();
    }
}
