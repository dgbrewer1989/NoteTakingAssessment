package com.note.taking.controllers;

import com.note.taking.models.NoteResponse;
import com.note.taking.models.Users;
import com.note.taking.services.NoteService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/note")
public class NoteController {

    private final NoteService service;

    public NoteController(NoteService service) {
        this.service = service;
    }

    @PostMapping
    public void createNote(@AuthenticationPrincipal Users user, @RequestBody String note) {
        service.createNote(user, note);
    }

    @GetMapping
    public NoteResponse getNotes(@AuthenticationPrincipal Users user) {
        return service.getNotes(user);
    }
}
