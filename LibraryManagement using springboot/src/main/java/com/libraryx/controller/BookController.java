package com.libraryx.controller;

import com.libraryx.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public String books(@RequestParam(required = false) String q, Model model) {
        model.addAttribute("books",       q != null && !q.isBlank()
                                          ? bookService.search(q)
                                          : bookService.findAll());
        model.addAttribute("searchQuery", q);
        return "admin/books";
    }

    @PostMapping("/add")
    public String addBook(
            @RequestParam String title,
            @RequestParam String authorName,
            @RequestParam(required = false) String isbn,
            @RequestParam(required = false) String genre,
            @RequestParam(required = false, defaultValue = "") String description,
            @RequestParam int totalCopies,
            RedirectAttributes ra) {
        try {
            bookService.save(title, isbn, genre, description, totalCopies, authorName);
            ra.addFlashAttribute("successMsg", "Book \"" + title + "\" added successfully.");
        } catch (Exception e) {
            ra.addFlashAttribute("errorMsg", "Failed to add book: " + e.getMessage());
        }
        return "redirect:/books";
    }

    @PostMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id, RedirectAttributes ra) {
        try {
            bookService.delete(id);
            ra.addFlashAttribute("successMsg", "Book deleted.");
        } catch (Exception e) {
            ra.addFlashAttribute("errorMsg", "Cannot delete: book may have active issue records.");
        }
        return "redirect:/books";
    }
}
