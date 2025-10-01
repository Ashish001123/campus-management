package com.ashish.campus.controller;

import com.ashish.campus.model.Book;
import com.ashish.campus.repository.LibraryRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/library")
public class LibraryController {

    private final LibraryRepository libraryRepository;

    public LibraryController(LibraryRepository libraryRepository) {
        this.libraryRepository = libraryRepository;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("books", libraryRepository.findAll());
        return "library/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("book", new Book(0, "", "", false));
        return "library/new";
    }

    @PostMapping
    public String create(@ModelAttribute Book book) {
        libraryRepository.save(book);
        return "redirect:/library";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable int id) {
        libraryRepository.deleteById(id);
        return "redirect:/library";
    }

    @PostMapping("/{id}/toggle-issue")
    public String toggleIssue(@PathVariable int id, @RequestParam("issued") boolean issued) {
        libraryRepository.setIssued(id, issued);
        return "redirect:/library";
    }
}


