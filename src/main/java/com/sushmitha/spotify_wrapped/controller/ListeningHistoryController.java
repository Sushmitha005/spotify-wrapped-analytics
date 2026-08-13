package com.sushmitha.spotify_wrapped.controller;

import com.sushmitha.spotify_wrapped.entity.ListeningHistory;
import com.sushmitha.spotify_wrapped.service.ListeningHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/listening-history")
public class ListeningHistoryController {

    @Autowired
    private ListeningHistoryService listeningHistoryService;

    @GetMapping
    public List<ListeningHistory> getAllListeningHistory() {
        return listeningHistoryService.getAllListeningHistory();
    }
    @GetMapping("/{id}")
    public ListeningHistory getListeningHistoryById(@PathVariable Long id) {
        return listeningHistoryService.getListeningHistoryById(id);
    }

    @PostMapping
    public ListeningHistory saveListeningHistory(@RequestBody ListeningHistory history) {
        return listeningHistoryService.saveListeningHistory(history);
    }
    @PutMapping("/{id}")
    public ListeningHistory updateListeningHistory(
            @PathVariable Long id,
            @RequestBody ListeningHistory history) {

        return listeningHistoryService.updateListeningHistory(id, history);
    }

    @DeleteMapping("/{id}")
    public void deleteListeningHistory(@PathVariable Long id) {
        listeningHistoryService.deleteListeningHistory(id);
    }
    @GetMapping("/device/{device}")
    public List<ListeningHistory> getByDeviceType(@PathVariable String device) {
        return listeningHistoryService.getByDeviceType(device);
    }

    @GetMapping("/recent")
    public List<ListeningHistory> getRecentHistory() {
        return listeningHistoryService.getRecentHistory();
    }
}
