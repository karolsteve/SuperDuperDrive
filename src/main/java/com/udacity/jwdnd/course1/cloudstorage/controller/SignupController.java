package com.udacity.jwdnd.course1.cloudstorage.controller;

import com.udacity.jwdnd.course1.cloudstorage.exception.SignUpException;
import com.udacity.jwdnd.course1.cloudstorage.model.User;
import com.udacity.jwdnd.course1.cloudstorage.services.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * @author Steve Tchatchouang
 */
@Slf4j
@RequiredArgsConstructor
@Controller
@RequestMapping("/signup")
public class SignupController {
    private final UserService userService;

    @GetMapping
    public String signup() {
        return "signup";
    }

    @PostMapping
    public String signup(@ModelAttribute User user, Model model) {
        try {
            userService.createUser(user);
            model.addAttribute("signupSuccess", true);
        } catch (SignUpException e) {
            log.error("Error in signup", e);
            model.addAttribute("signupError", e.getMessage());
        }
        return "redirect:/login";
    }
}
