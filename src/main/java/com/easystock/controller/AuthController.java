
package com.easystock.controller;

import com.easystock.model.RegistrationForm;
import com.easystock.model.Role;
import com.easystock.model.User;
import com.easystock.repository.UserRepository;

import jakarta.validation.Valid;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Display registration page
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("registrationForm", new RegistrationForm());
        return "register";
    }

    // Register a new user
    @PostMapping("/register")
    public String registerUser(
            @Valid @ModelAttribute("registrationForm") RegistrationForm form,
            BindingResult result,
            Model model) {

        if (userRepository.existsByEmail(form.getEmail())) {
            result.rejectValue("email", "email.exists",
                    "An account with this email already exists");
        }

        if (!form.getPassword().equals(form.getConfirmPassword())) {
            result.rejectValue("confirmPassword", "password.mismatch",
                    "Passwords do not match");
        }

        if (result.hasErrors()) {
            return "register";
        }

        User user = new User();
        user.setFullName(form.getFullName());
        user.setEmail(form.getEmail());
        user.setPasswordHash(passwordEncoder.encode(form.getPassword()));

        // New registrations receive VIEWER permissions
        user.setRole(Role.VIEWER);

        userRepository.save(user);

        return "redirect:/login?registered";
    }

    // Display login page
    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }
}
