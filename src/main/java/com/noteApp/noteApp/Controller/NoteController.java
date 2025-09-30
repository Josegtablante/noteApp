package com.noteApp.noteApp.Controller;

import com.noteApp.noteApp.Entity.Note;
import com.noteApp.noteApp.Repository.NoteRepository;
import com.noteApp.noteApp.Service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/note")
public class NoteController {

    @Autowired
    private NoteRepository noteRepository;

    @Autowired
    private NoteService noteService;

    @GetMapping
    private List<Note> getAllNote() {
        return noteService.getAllNote();
    }

    @GetMapping("/{id}")
    private Optional<Note> getNoteById(@PathVariable Long id) {
        return noteService.getNoteById(id);
    }

//    @GetMapping
//    public ResponseEntity<List<Note>> getAllActiveNotes() {
//        List<Note> notes = noteService.getAllActiveNotes();
//        return ResponseEntity.ok(notes);
//    }

//    @GetMapping("/archived")
//    public ResponseEntity<List<Note>> getAllArchivedNotes() {
//        List<Note> notes = noteService.getAllArchivedNotes();
//        return ResponseEntity.ok(notes);
//    }

//    @GetMapping("/category/{categoryId}")
//    public ResponseEntity<List<Note>> getNotesByCategory(
//            @PathVariable Long categoryId,
//            @RequestParam(defaultValue = "false") Boolean archived) {
//        List<Note> notes = noteService.getNotesByCategory(categoryId, archived);
//        return ResponseEntity.ok(notes);
//    }

    @PutMapping("/{id}/archive")
    public ResponseEntity<Note> archiveNote(@PathVariable Long id) {
        return noteService.archiveNote(id)
                .map(note -> ResponseEntity.ok(note))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/unarchive")
    public ResponseEntity<Note> unarchiveNote(@PathVariable Long id){
        return noteService.unarchiveNote(id)
                .map(note -> ResponseEntity.ok(note))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/note")
    private ResponseEntity<Object> createNote(@RequestParam String title, @RequestParam String content){

        if (title.isEmpty() || content.isEmpty()) {
            return new ResponseEntity<>("Missing data", HttpStatus.FORBIDDEN);
        }
        Note createnote = new Note(title,content);
        noteRepository.save(createnote);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @PostMapping
    public ResponseEntity<Note> createNote(@RequestBody Note note) {
        Note createdNote = noteService.createNote(note);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdNote);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Note> updateNote(@PathVariable Long id, @RequestBody Note note){
        return noteService.updateNote(id,note)
                .map(notes -> ResponseEntity.ok(notes))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteNote(@PathVariable Long id){
        noteService.deleteNote(id);
        return ResponseEntity.ok(id);
    }
}
