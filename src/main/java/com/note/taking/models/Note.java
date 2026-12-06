package com.note.taking.models;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
public class Note {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column
    public String note;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    public Users users;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    public LocalDateTime created_at;

    protected Note() {
    }

    public Note(String note, Users users) {
        this.note = note;
        this.users = users;
    }
}
