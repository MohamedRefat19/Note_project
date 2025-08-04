package com.NoteProject.NoteProject.Controller;

import com.NoteProject.NoteProject.Model.Note;
import com.NoteProject.NoteProject.Service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/notes")
public class NoteController {
    @Autowired
    private NoteService noteService;

    @PostMapping
    public Note createNote(@RequestBody Note note, Principal principal) {
        return noteService.createNote(note.getTittle(), note.getContent(), principal.getName());
    }

    @GetMapping
    public List<Note> getNotes(Principal principal) {
        return noteService.getAllNotesForUser(principal.getName());
    }

    @PutMapping("/{id}")
    public Note update(@PathVariable Long id, @RequestBody Note note) {
        return noteService.updateNote(id, note.getTittle(), note.getContent());
    }
}
