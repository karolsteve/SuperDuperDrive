package com.udacity.jwdnd.course1.cloudstorage.controller;

import com.udacity.jwdnd.course1.cloudstorage.model.Credential;
import com.udacity.jwdnd.course1.cloudstorage.services.CredentialService;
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
@RequiredArgsConstructor
@RequestMapping("/credential")
public class CredentialController {
    private final CredentialService credentialService;

    @PostMapping
    String addOrUpdateCredential(Credential credential, Authentication authentication, Model model) {
        credentialService.createOrUpdateCredential(credential, authentication);
        model.addAttribute("success", true);
        return "result";
    }

    @GetMapping("/delete")
    String deleteCredential(@RequestParam("id") Integer credentialId, Model model) {
        credentialService.deleteCredential(credentialId);
        model.addAttribute("success", true);
        return "result";
    }
}
