package com.noteApp.noteApp.Repository;

import com.noteApp.noteApp.Entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {

//    @Query("SELECT DISTINCT n FROM Note n LEFT JOIN FETCH n.categories WHERE n.isArchived = :isArchived ORDER BY n.updatedAt DESC")
//    List<Note> findByIsArchivedWithCategories(@Param("isArchived") Boolean isArchived);

    //@Query("SELECT DISTINCT n FROM Note n JOIN n.categories c WHERE c.id = :categoryId AND n.isArchived = :isArchived ORDER BY n.updatedAt DESC")
    //List<Note> findByIsArchivedAndCategoryId(@Param("isArchived") Boolean isArchived, @Param("categoryId") Long categoryId);
}
