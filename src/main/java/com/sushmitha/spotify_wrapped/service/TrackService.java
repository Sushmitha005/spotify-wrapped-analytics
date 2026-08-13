package com.sushmitha.spotify_wrapped.service;

import com.sushmitha.spotify_wrapped.entity.Track;
import com.sushmitha.spotify_wrapped.repository.TrackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrackService {

    @Autowired
    private TrackRepository trackRepository;

    public List<Track> getAllTracks() {
        return trackRepository.findAll();
    }
    public Track getTrackById(String id) {
        return trackRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Track not found"));
    }

    public Track saveTrack(Track track) {
        return trackRepository.save(track);
    }
    public Track updateTrack(String id, Track updatedTrack) {

        Track existingTrack = trackRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Track not found"));

        existingTrack.setTrackName(updatedTrack.getTrackName());
        existingTrack.setArtistId(updatedTrack.getArtistId());
        existingTrack.setAlbumId(updatedTrack.getAlbumId());
        existingTrack.setGenre(updatedTrack.getGenre());
        existingTrack.setDurationMinutes(updatedTrack.getDurationMinutes());
        existingTrack.setReleaseYear(updatedTrack.getReleaseYear());
        existingTrack.setIsExplicit(updatedTrack.getIsExplicit());
        existingTrack.setLanguage(updatedTrack.getLanguage());

        return trackRepository.save(existingTrack);
    }

    public void deleteTrack(String id) {

        Track existingTrack = trackRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Track not found"));

        trackRepository.delete(existingTrack);
    }
    public List<Track> getTracksByGenre(String genre) {
        return trackRepository.findTracksByGenre(genre);
    }

    public List<Track> getLongestTracks() {
        return trackRepository.findLongestTracks();
    }
}
