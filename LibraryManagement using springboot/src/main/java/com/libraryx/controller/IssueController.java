package com.libraryx.controller;

import com.libraryx.service.BookService;
import com.libraryx.service.IssueService;
import com.libraryx.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/issue")
public class IssueController {

    private final IssueService issueService;
    private final BookService bookService;
    private final UserService userService;

    public IssueController(IssueService issueService,
                           BookService bookService,
                           UserService userService) {
        this.issueService = issueService;
        this.bookService  = bookService;
        this.userService  = userService;
    }

    @GetMapping
    public String issuePage(Model model) {
        model.addAttribute("issueRecords", issueService.findAll());
        model.addAttribute("books",        bookService.findAll());
        model.addAttribute("members",      userService.findAllUsers());
        return "admin/issue";
    }

    @PostMapping("/book")
    public String issueBook(@RequestParam Long userId,
                            @RequestParam Long bookId,
                            RedirectAttributes ra) {
        try {
            issueService.issueBook(userId, bookId);
            ra.addFlashAttribute("successMsg", "Book issued successfully.");
        } catch (Exception e) {
            ra.addFlashAttribute("errorMsg", e.getMessage());
        }
        return "redirect:/issue";
    }

    @PostMapping("/return/{recordId}")
    public String returnBook(@PathVariable Long recordId, RedirectAttributes ra) {
        try {
            issueService.returnBook(recordId);
            ra.addFlashAttribute("successMsg", "Book returned successfully.");
        } catch (Exception e) {
            ra.addFlashAttribute("errorMsg", e.getMessage());
        }
        return "redirect:/issue";
    }
}
