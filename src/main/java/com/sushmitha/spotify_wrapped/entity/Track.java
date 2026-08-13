package com.sushmitha.spotify_wrapped.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tracks")
public class Track {

    @Id
    @Column(name = "track_id")
    private String trackId;

    @Column(name = "track_name")
    private String trackName;

    @Column(name = "artist_id")
    private String artistId;

    @Column(name = "album_id")
    private String albumId;

    @Column(name = "genre")
    private String genre;

    @Column(name = "duration_minutes")
    private Double durationMinutes;

    @Column(name = "release_year")
    private Integer releaseYear;

    @Column(name = "is_explicit")
    private String isExplicit;

    @Column(name = "language")
    private String language;

    public Track() {}

    public String getTrackId() { return trackId; }
    public void setTrackId(String trackId) { this.trackId = trackId; }

    public String getTrackName() { return trackName; }
    public void setTrackName(String trackName) { this.trackName = trackName; }

    public String getArtistId() { return artistId; }
    public void setArtistId(String artistId) { this.artistId = artistId; }

    public String getAlbumId() { return albumId; }
    public void setAlbumId(String albumId) { this.albumId = albumId; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public Double getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(Double durationMinutes) { this.durationMinutes = durationMinutes; }

    public Integer getReleaseYear() { return releaseYear; }
    public void setReleaseYear(Integer releaseYear) { this.releaseYear = releaseYear; }

    public String getIsExplicit() { return isExplicit; }
    public void setIsExplicit(String isExplicit) { this.isExplicit = isExplicit; }

    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }

}
