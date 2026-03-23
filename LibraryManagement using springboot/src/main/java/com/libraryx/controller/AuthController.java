package com.libraryx.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    @GetMapping("/login")
    public String loginPage(
            Authentication auth,
            @RequestParam(required = false) String error,
            @RequestParam(required = false) String logout,
            Model model) {

        // Already logged in → redirect
        if (auth != null && auth.isAuthenticated()) {
            boolean isAdmin = auth.getAuthorities().stream()
                    .anyMatch(a -> a.getAuthority().startsWith("ROLE_ADMIN")
                               || a.getAuthority().equals("ROLE_SUPER_ADMIN"));
            return isAdmin ? "redirect:/dashboard" : "redirect:/my-books";
        }

        if (error != null)  model.addAttribute("errorMsg",  "Invalid email or password.");
        if (logout != null) model.addAttribute("logoutMsg", "You have been signed out.");

        return "login";
    }
}
