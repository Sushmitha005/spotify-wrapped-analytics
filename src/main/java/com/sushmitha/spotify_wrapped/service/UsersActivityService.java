package com.sushmitha.spotify_wrapped.service;

import com.sushmitha.spotify_wrapped.entity.UsersActivity;
import com.sushmitha.spotify_wrapped.repository.UsersActivityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsersActivityService {

    @Autowired
    private UsersActivityRepository userRepository;

    public List<UsersActivity> getAllUsers() {
        return userRepository.findAll();
    }
    public UsersActivity getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public UsersActivity saveUser(UsersActivity user) {
        return userRepository.save(user);
    }
    public UsersActivity updateUsersActivity(Long id,
                                             UsersActivity updatedActivity) {

        UsersActivity existingActivity =
                userRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Activity not found"));

        existingActivity.setUserId(updatedActivity.getUserId());
        existingActivity.setUserName(updatedActivity.getUserName());
        existingActivity.setCountryId(updatedActivity.getCountryId());
        existingActivity.setCountryName(updatedActivity.getCountryName());
        existingActivity.setSubscriptionType(updatedActivity.getSubscriptionType());
        existingActivity.setAccountCreatedDate(updatedActivity.getAccountCreatedDate());
        existingActivity.setActivityDate(updatedActivity.getActivityDate());

        return userRepository.save(existingActivity);
    }

    public void deleteUsersActivity(Long id) {

        UsersActivity existingActivity =
                userRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Activity not found"));

        userRepository.delete(existingActivity);
    }
    public List<UsersActivity> getUsersBySubscription(String type) {
        return userRepository.findUsersBySubscription(type);
    }

    public List<UsersActivity> getOldestUsers() {
        return userRepository.findOldestUsers();
    }
}
