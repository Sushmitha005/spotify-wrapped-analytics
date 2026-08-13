package com.sushmitha.spotify_wrapped.controller;

import com.sushmitha.spotify_wrapped.entity.Album;
import com.sushmitha.spotify_wrapped.service.AlbumService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/albums")
public class AlbumController {

    @Autowired
    private AlbumService albumService;

    @GetMapping("/{id}")
    public Album getAlbumById(@PathVariable String id) {
        return albumService.getAlbumById(id);
    }

    @PostMapping
    public Album saveAlbum(@RequestBody Album album) {
        return albumService.saveAlbum(album);
    }
    @PutMapping("/{id}")
    public Album updateAlbum(@PathVariable String id,
                             @RequestBody Album album) {
        return albumService.updateAlbum(id, album);
    }

    @DeleteMapping("/{id}")
    public void deleteAlbum(@PathVariable String id) {
        albumService.deleteAlbum(id);
    }
    @GetMapping("/latest")
    public List<Album> getLatestAlbums() {
        return albumService.getLatestAlbums();
    }

    @GetMapping("/artist/{artistId}")
    public List<Album> getAlbumsByArtist(@PathVariable String artistId) {
        return albumService.getAlbumsByArtist(artistId);
    }
}
