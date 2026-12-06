package com.note.taking.services;

import com.note.taking.dao.NoteDTO;
import com.note.taking.models.Note;
import com.note.taking.models.NoteResponse;
import com.note.taking.models.Users;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class NoteService {
    private final NoteDTO dto;

    public NoteService(NoteDTO dto) {
        this.dto = dto;
    }

    public void createNote(Users user, String note) {
        dto.saveAndFlush(new Note(note, user));
    }

    public NoteResponse getNotes(Users user) {
        List<Note> i = dto.findAllByUsers(user);
        return i.stream().map(e -> e.note).collect(Collectors.collectingAndThen(
                Collectors.toList(), NoteResponse::new));
    }
}
