package com.sushmitha.spotify_wrapped.controller;

import com.sushmitha.spotify_wrapped.entity.Track;
import com.sushmitha.spotify_wrapped.service.TrackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tracks")
public class TrackController {

    @Autowired
    private TrackService trackService;

    @GetMapping("/{id}")
    public Track getTrackById(@PathVariable String id) {
        return trackService.getTrackById(id);
    }

    @PostMapping
    public Track saveTrack(@RequestBody Track track) {
        return trackService.saveTrack(track);
    }
    @PutMapping("/{id}")
    public Track updateTrack(@PathVariable String id,
                             @RequestBody Track track) {
        return trackService.updateTrack(id, track);
    }

    @DeleteMapping("/{id}")
    public void deleteTrack(@PathVariable String id) {
        trackService.deleteTrack(id);
    }
    @GetMapping("/genre/{genre}")
    public List<Track> getTracksByGenre(@PathVariable String genre) {
        return trackService.getTracksByGenre(genre);
    }

    @GetMapping("/longest")
    public List<Track> getLongestTracks() {
        return trackService.getLongestTracks();
    }
}
