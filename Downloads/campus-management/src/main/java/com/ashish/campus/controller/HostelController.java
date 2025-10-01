package com.ashish.campus.controller;

import com.ashish.campus.model.Room;
import com.ashish.campus.repository.HostelRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/hostel")
public class HostelController {

    private final HostelRepository hostelRepository;

    public HostelController(HostelRepository hostelRepository) {
        this.hostelRepository = hostelRepository;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("rooms", hostelRepository.findAll());
        return "hostel/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("room", new Room(0, "", null));
        return "hostel/new";
    }

    @PostMapping
    public String create(@ModelAttribute Room room) {
        hostelRepository.save(room);
        return "redirect:/hostel";
    }

    @PostMapping("/{id}/assign")
    public String assign(@PathVariable int id, @RequestParam("occupant") String occupant) {
        hostelRepository.assignRoom(id, occupant);
        return "redirect:/hostel";
    }

    @PostMapping("/{id}/vacate")
    public String vacate(@PathVariable int id) {
        hostelRepository.vacateRoom(id);
        return "redirect:/hostel";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable int id) {
        hostelRepository.deleteById(id);
        return "redirect:/hostel";
    }
}


