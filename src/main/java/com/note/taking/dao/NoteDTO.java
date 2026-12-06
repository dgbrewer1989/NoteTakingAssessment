package com.note.taking.dao;

import com.note.taking.models.Note;
import com.note.taking.models.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NoteDTO extends JpaRepository<Note, Long> {
    List<Note> findAllByUsers(Users user);
}
