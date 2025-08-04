package com.NoteProject.NoteProject.Repository;

import com.NoteProject.NoteProject.Model.Note;
import com.NoteProject.NoteProject.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NoteRepo extends JpaRepository<Note,Long> {
    List<Note>findByUser(User user);
}
