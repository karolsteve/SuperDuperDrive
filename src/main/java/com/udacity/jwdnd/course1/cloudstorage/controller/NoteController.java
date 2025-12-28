package com.udacity.jwdnd.course1.cloudstorage.controller;

import com.udacity.jwdnd.course1.cloudstorage.model.Note;
import com.udacity.jwdnd.course1.cloudstorage.services.NoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * @author Steve Tchatchouang
 */
@Controller
@RequestMapping("/note")
@RequiredArgsConstructor
public class NoteController {
    private final NoteService noteService;

    @PostMapping
    public String addOrUpdateNote(Note notario, Authentication authentication, Model model) {
        System.out.println(notario);
        noteService.createOrUpdateNote(notario, authentication);
        model.addAttribute("success", true);
        return "result";
    }

    @GetMapping("/delete")
    public String deleteNote(@RequestParam("id") Integer noteId, Model model) {
        noteService.deleteNote(noteId);
        model.addAttribute("success", true);
        return "result";
    }
}
