package com.sushmitha.spotify_wrapped.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "users_activity")
public class UsersActivity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "activity_id")
    private Long activityId;

    @Column(name = "user_id")
    private Integer userId;

    @Column(name = "user_name")
    private String userName;

    @Column(name = "country_id")
    private String countryId;

    @Column(name = "country_name")
    private String countryName;

    @Column(name = "subscription_type")
    private String subscriptionType;

    @Column(name = "account_created_date")
    private String accountCreatedDate;

    @Column(name = "activity_date")
    private LocalDate activityDate;

    public UsersActivity() {
    }

    public Long getActivityId() { return activityId; }
    public void setActivityId(Long activityId) { this.activityId = activityId; }

    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public String getCountryId() { return countryId; }
    public void setCountryId(String countryId) { this.countryId = countryId; }

    public String getCountryName() { return countryName; }
    public void setCountryName(String countryName) { this.countryName = countryName; }

    public String getSubscriptionType() { return subscriptionType; }
    public void setSubscriptionType(String subscriptionType) { this.subscriptionType = subscriptionType; }

    public String getAccountCreatedDate() { return accountCreatedDate; }
    public void setAccountCreatedDate(String accountCreatedDate) { this.accountCreatedDate = accountCreatedDate; }

    public LocalDate getActivityDate() { return activityDate; }
    public void setActivityDate(LocalDate activityDate) { this.activityDate = activityDate; }
}
