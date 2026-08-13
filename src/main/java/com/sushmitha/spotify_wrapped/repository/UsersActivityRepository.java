package com.sushmitha.spotify_wrapped.repository;

import com.sushmitha.spotify_wrapped.entity.UsersActivity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface UsersActivityRepository extends JpaRepository<UsersActivity, Long> {
    @Query("SELECT u FROM UsersActivity u WHERE u.subscriptionType = :type")
    List<UsersActivity> findUsersBySubscription(String type);

    @Query("SELECT u FROM UsersActivity u ORDER BY u.accountCreatedDate")
    List<UsersActivity> findOldestUsers();
}
