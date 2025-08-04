package com.NoteProject.NoteProject.Service;

import com.NoteProject.NoteProject.Model.Note;
import com.NoteProject.NoteProject.Model.User;
import com.NoteProject.NoteProject.Repository.NoteRepo;
import com.NoteProject.NoteProject.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NoteService {
    @Autowired
    private NoteRepo noteRepo;
    @Autowired
    private UserRepo userRepo;

    public Note createNote(String title, String content, String username) {
        User user = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Note note = new Note();
        note.setTittle(title);
        note.setContent(content);
        note.setCreatedAt(LocalDateTime.now());
        note.setUser(user);
        return noteRepo.save(note);
    }

    public List<Note> getAllNotesForUser(String username) {
        User user = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return noteRepo.findByUser(user);
    }

    public Note updateNote(Long id, String newTitle, String newContent) {
        Note note = noteRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Note not found"));

        note.setTittle(newTitle);
        note.setContent(newContent);
        return noteRepo.save(note);
    }
    public void deleteNote(Long id) {
        if (!noteRepo.existsById(id)) {
            throw new RuntimeException("Note not found");
        }
        noteRepo.deleteById(id);
    }
}
