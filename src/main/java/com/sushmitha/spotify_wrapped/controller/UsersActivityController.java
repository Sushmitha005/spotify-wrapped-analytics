package com.sushmitha.spotify_wrapped.controller;

import com.sushmitha.spotify_wrapped.entity.UsersActivity;
import com.sushmitha.spotify_wrapped.service.UsersActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UsersActivityController {

    @Autowired
    private UsersActivityService usersActivityService;

    @GetMapping
    public List<UsersActivity> getAllUsers() {
        return usersActivityService.getAllUsers();
    }
    @GetMapping("/{id}")
    public UsersActivity getUserById(@PathVariable Long id) {
        return usersActivityService.getUserById(id);
    }
    @PostMapping
    public UsersActivity saveUser(@RequestBody UsersActivity user) {
        return usersActivityService.saveUser(user);
    }
    @PutMapping("/{id}")
    public UsersActivity updateUsersActivity(
            @PathVariable Long id,
            @RequestBody UsersActivity activity) {

        return usersActivityService.updateUsersActivity(id, activity);
    }

    @DeleteMapping("/{id}")
    public void deleteUsersActivity(@PathVariable Long id) {
        usersActivityService.deleteUsersActivity(id);
    }
    @GetMapping("/subscription/{type}")
    public List<UsersActivity> getUsersBySubscription(@PathVariable String type) {
        return usersActivityService.getUsersBySubscription(type);
    }

    @GetMapping("/oldest")
    public List<UsersActivity> getOldestUsers() {
        return usersActivityService.getOldestUsers();
    }
}
