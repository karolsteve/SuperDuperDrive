package com.udacity.jwdnd.course1.cloudstorage.controller;

import com.udacity.jwdnd.course1.cloudstorage.model.Credential;
import com.udacity.jwdnd.course1.cloudstorage.model.File;
import com.udacity.jwdnd.course1.cloudstorage.model.Note;
import com.udacity.jwdnd.course1.cloudstorage.services.CredentialService;
import com.udacity.jwdnd.course1.cloudstorage.services.EncryptionService;
import com.udacity.jwdnd.course1.cloudstorage.services.FileService;
import com.udacity.jwdnd.course1.cloudstorage.services.NoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.List;

/**
 * @author Steve Tchatchouang
 */
@Controller
@RequiredArgsConstructor
public class HomeController {
    private final FileService fileService;
    private final NoteService noteService;
    private final CredentialService credentialService;

    @GetMapping("/home")
    public String home() {
        return "home";
    }

    @ModelAttribute("files")
    public List<File> getFiles(Authentication authentication) {
        return fileService.getUserFiles(authentication);
    }

    @ModelAttribute("notes")
    public List<Note> getNotes(Authentication authentication) {
        return noteService.getUserNotes(authentication);
    }

    @ModelAttribute("credentials")
    public List<Credential> getCredentials(Authentication authentication) {
        return credentialService.getUserCredentials(authentication);
    }

    @ModelAttribute("encryptionService")
    public EncryptionService getEncryptionService(EncryptionService encryptionService) {
        return encryptionService;
    }
}
