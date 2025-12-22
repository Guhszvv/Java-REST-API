package dev.guhs.challenge.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
public class AuthToken {

    @Id
    @Column(nullable = false, unique = true)
    private String token;

    @OneToOne
    @JoinColumn(unique = true)
    private User user;

    private LocalDateTime createdAt;

    public AuthToken() {}

    public AuthToken(User user) {
        this.token = UUID.randomUUID().toString();
        this.user = user;
        this.createdAt = LocalDateTime.now();
    }

    public String getToken() {
        return token;
    }

    public User getUser() {
        return user;
    }

}