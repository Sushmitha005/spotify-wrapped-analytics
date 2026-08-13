package com.sushmitha.spotify_wrapped.entity;

import jakarta.persistence.*;


@Entity
@Table(name = "listening_history")
public class ListeningHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "listen_id")
    private Long listenId;

    @Column(name = "user_id")
    private Integer userId;

    @Column(name = "track_id")
    private String trackId;

    @Column(name = "play_timestamp")
    private Integer playTimestamp;

    @Column(name = "device_type")
    private String deviceType;

    public ListeningHistory() {
    }

    public Long getListenId() { return listenId; }
    public void setListenId(Long listenId) { this.listenId = listenId; }

    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public String getTrackId() { return trackId; }
    public void setTrackId(String trackId) { this.trackId = trackId; }

    public Integer getPlayTimestamp() { return playTimestamp; }
    public void setPlayTimestamp(Integer playTimestamp) { this.playTimestamp = playTimestamp; }

    public String getDeviceType() { return deviceType; }
    public void setDeviceType(String deviceType) { this.deviceType = deviceType; }
}
