package com.ashish.campus.controller;

import com.ashish.campus.model.Faculty;
import com.ashish.campus.repository.FacultyRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/faculty")
public class FacultyController {

    private final FacultyRepository facultyRepository;

    public FacultyController(FacultyRepository facultyRepository) {
        this.facultyRepository = facultyRepository;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("faculty", facultyRepository.findAll());
        return "faculty/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("facultyMember", new Faculty(0, "", "", ""));
        return "faculty/new";
    }

    @PostMapping
    public String create(@ModelAttribute("facultyMember") Faculty faculty) {
        facultyRepository.save(faculty);
        return "redirect:/faculty";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable int id) {
        facultyRepository.deleteById(id);
        return "redirect:/faculty";
    }
}


