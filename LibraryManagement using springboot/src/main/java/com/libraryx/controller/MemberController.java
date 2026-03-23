package com.libraryx.controller;

import com.libraryx.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/members")
public class MemberController {

    private final UserService userService;

    public MemberController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String members(Model model) {
        model.addAttribute("members", userService.findAllMembers());
        return "admin/members";
    }

    @PostMapping("/add")
    public String addMember(@RequestParam String name,
                            @RequestParam String email,
                            @RequestParam String password,
                            @RequestParam(required = false) String phone,
                            RedirectAttributes ra) {
        try {
            userService.createMember(name, email, password, phone);
            ra.addFlashAttribute("successMsg", "Member \"" + name + "\" added.");
        } catch (Exception e) {
            ra.addFlashAttribute("errorMsg", e.getMessage());
        }
        return "redirect:/members";
    }

    @PostMapping("/toggle/{id}")
    public String toggleMember(@PathVariable Long id, RedirectAttributes ra) {
        try {
            userService.toggleEnabled(id);
            ra.addFlashAttribute("successMsg", "Member status updated.");
        } catch (Exception e) {
            ra.addFlashAttribute("errorMsg", e.getMessage());
        }
        return "redirect:/members";
    }

    @PostMapping("/delete/{id}")
    public String deleteMember(@PathVariable Long id, RedirectAttributes ra) {
        try {
            userService.delete(id);
            ra.addFlashAttribute("successMsg", "Member removed.");
        } catch (Exception e) {
            ra.addFlashAttribute("errorMsg", "Cannot delete member with active records.");
        }
        return "redirect:/members";
    }
}
