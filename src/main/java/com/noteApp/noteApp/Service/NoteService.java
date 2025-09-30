package com.noteApp.noteApp.Service;

import com.noteApp.noteApp.Entity.Note;
import com.noteApp.noteApp.Repository.NoteRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class NoteService {

    @Autowired
    NoteRepository noteRepository;

    //optener todas las notas
    public List<Note> getAllNote(){
        return noteRepository.findAll();
    }

    //obtener notas por id
    public Optional<Note> getNoteById(Long id) {
        return noteRepository.findById(id);
    }

//    public List<Note> getAllActiveNotes() {
//        return noteRepository.findByIsArchivedWithCategories(false);
//    }

//    public List<Note> getAllArchivedNotes() {
//        return noteRepository.findByIsArchivedWithCategories(true);
//    }

//    public List<Note> getNotesByCategory(Long categoryId, Boolean isArchived) {
//        return noteRepository.findByIsArchivedAndCategoryId(isArchived, categoryId);
//    }

    //archivar notas
    public Optional<Note> archiveNote(Long id){
        return noteRepository.findById(id)
                .map(note -> {
                    note.setArchived(true);
                    return noteRepository.save(note);
                });
    }

    //archivar notas
    public Optional<Note> unarchiveNote(Long id){
        return noteRepository.findById(id)
                .map(note -> {
                    note.setArchived(false);
                    return noteRepository.save(note);
                });
    }

    //crear notas
    public Note createNote(Note note) {
        note.setArchived(false);
        return noteRepository.save(note);
    }

    public Optional<Note> updateNote(Long id, Note noteDetails) {
        return noteRepository.findById(id)
                .map(note -> {
                    note.setTitle(noteDetails.getTitle());
                    note.setContent(noteDetails.getContent());
                    return noteRepository.save(note);
                });
    }

    public boolean deleteNote(Long id) {
        return noteRepository.findById(id)
                .map(note -> {
                    noteRepository.delete(note);
                    return true;
                })
                .orElse(false);
    }



}
