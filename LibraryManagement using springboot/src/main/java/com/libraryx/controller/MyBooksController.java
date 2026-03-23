package com.libraryx.controller;

import com.libraryx.entity.User;
import com.libraryx.repository.UserRepository;
import com.libraryx.service.IssueService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MyBooksController {

    private final IssueService issueService;
    private final UserRepository userRepository;

    public MyBooksController(IssueService issueService, UserRepository userRepository) {
        this.issueService   = issueService;
        this.userRepository = userRepository;
    }

    @GetMapping("/my-books")
    public String myBooks(@AuthenticationPrincipal UserDetails principal, Model model) {
        User user = userRepository.findByEmail(principal.getUsername())
                .orElseThrow(() -> new IllegalStateException("User not found"));
        model.addAttribute("issueRecords", issueService.findByUser(user.getId()));
        model.addAttribute("currentUser",  user);
        return "user/my-books";
    }
}
