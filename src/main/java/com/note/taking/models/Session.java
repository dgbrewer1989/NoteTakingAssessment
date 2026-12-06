package com.note.taking.models;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.time.LocalDateTime;

@Entity
public class Session {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    public Users users;

    @Column(nullable = false, unique = true)
    public String hash_id;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    public LocalDateTime created_at;

    @Column(nullable = false)
    public Instant expires_at;

    protected Session() {
    }

    public Session(Users users, String hash_id) {
        this.users = users;
        this.hash_id = hash_id;
    }

    public Session(Users users, String hash_id, Instant expires_at) {
        this.users = users;
        this.hash_id = hash_id;
        this.expires_at = expires_at;
    }
}
