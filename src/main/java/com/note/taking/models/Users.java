package com.note.taking.models;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column
    public String username;

    @Column
    public String password;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    public LocalDateTime created_at;

    protected Users() {
    }

    public Users(String username, String password) {
        this.username = username;
        this.password = password;
    }
}
