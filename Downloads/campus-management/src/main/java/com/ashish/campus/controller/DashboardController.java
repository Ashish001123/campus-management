package com.ashish.campus.controller;

import com.ashish.campus.repository.FacultyRepository;
import com.ashish.campus.repository.HostelRepository;
import com.ashish.campus.repository.LibraryRepository;
import com.ashish.campus.repository.StudentRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final StudentRepository studentRepository;
    private final FacultyRepository facultyRepository;
    private final LibraryRepository libraryRepository;
    private final HostelRepository hostelRepository;

    public DashboardController(
            StudentRepository studentRepository,
            FacultyRepository facultyRepository,
            LibraryRepository libraryRepository,
            HostelRepository hostelRepository
    ) {
        this.studentRepository = studentRepository;
        this.facultyRepository = facultyRepository;
        this.libraryRepository = libraryRepository;
        this.hostelRepository = hostelRepository;
    }

    @GetMapping({"/", "/dashboard"})
    public String dashboard(Model model) {
        int totalStudents = studentRepository.count();
        int totalFaculty = facultyRepository.count();
        int totalBooks = libraryRepository.count();
        int issuedBooks = libraryRepository.countIssued();
        int totalRooms = hostelRepository.count();
        int occupiedRooms = hostelRepository.countOccupied();

        model.addAttribute("totalStudents", totalStudents);
        model.addAttribute("totalFaculty", totalFaculty);
        model.addAttribute("totalBooks", totalBooks);
        model.addAttribute("issuedBooks", issuedBooks);
        model.addAttribute("totalRooms", totalRooms);
        model.addAttribute("occupiedRooms", occupiedRooms);

        return "dashboard";
    }
}


