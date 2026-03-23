package com.libraryx.controller;

import com.libraryx.service.BookService;
import com.libraryx.service.IssueService;
import com.libraryx.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final BookService bookService;
    private final UserService userService;
    private final IssueService issueService;

    public DashboardController(BookService bookService,
                               UserService userService,
                               IssueService issueService) {
        this.bookService  = bookService;
        this.userService  = userService;
        this.issueService = issueService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalBooks",     bookService.countAll());
        model.addAttribute("availBooks",     bookService.countAvailable());
        model.addAttribute("totalMembers",   userService.countMembers());
        model.addAttribute("issuedBooks",    issueService.countIssued());
        model.addAttribute("overdueBooks",   issueService.countOverdue());
        model.addAttribute("recentActivity", issueService.findRecent());
        return "admin/dashboard";
    }
}
