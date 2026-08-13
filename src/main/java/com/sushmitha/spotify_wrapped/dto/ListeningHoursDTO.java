package com.sushmitha.spotify_wrapped.dto;

public class ListeningHoursDTO {

    private Double totalListeningHours;

    public ListeningHoursDTO(Double totalListeningHours) {
        this.totalListeningHours = totalListeningHours;
    }

    public Double getTotalListeningHours() {
        return totalListeningHours;
    }

    public void setTotalListeningHours(Double totalListeningHours) {
        this.totalListeningHours = totalListeningHours;
    }
}
