package com.udacity.jwdnd.course1.cloudstorage.services;

import com.udacity.jwdnd.course1.cloudstorage.mapper.NoteMapper;
import com.udacity.jwdnd.course1.cloudstorage.model.Note;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author Steve Tchatchouang
 */
@Service
@RequiredArgsConstructor
public class NoteService {
    private final NoteMapper noteMapper;
    private final UserService userService;

    public void createOrUpdateNote(Note notario, Authentication authentication) {
        Note noteToInsertOrUpdate = notario.toBuilder()
                .userId(userService.getUserId(authentication.getName()))
                .build();

        if(noteToInsertOrUpdate.getNoteId() != null) {
            noteMapper.updateNote(noteToInsertOrUpdate);
        } else {
            noteMapper.insertNote(noteToInsertOrUpdate);
        }
    }

    public List<Note> getUserNotes(Authentication authentication) {
        return noteMapper.getUserNotes(userService.getUserId(authentication.getName()));
    }

    public void deleteNote(Integer noteId) {
        noteMapper.deleteNote(noteId);
    }
}
