package com.ashish.campus.cli;

import com.ashish.campus.model.*;
import com.ashish.campus.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class TerminalRunner implements CommandLineRunner {

    private final StudentRepository studentRepo;
    private final FacultyRepository facultyRepo;
    private final LibraryRepository libraryRepo;
    private final HostelRepository hostelRepo;

    public TerminalRunner(StudentRepository studentRepo, FacultyRepository facultyRepo,
                          LibraryRepository libraryRepo, HostelRepository hostelRepo){
        this.studentRepo = studentRepo; this.facultyRepo = facultyRepo;
        this.libraryRepo = libraryRepo; this.hostelRepo = hostelRepo;
    }

    @Override
    public void run(String... args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Campus Management System (Terminal) ===");
        boolean exit=false;
        while(!exit){
            System.out.println();
            System.out.println("1. Student Management");
            System.out.println("2. Faculty Management");
            System.out.println("3. Library Management");
            System.out.println("4. Hostel Management");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            String choice = sc.nextLine().trim();
            switch(choice){
                case "1": studentMenu(sc); break;
                case "2": facultyMenu(sc); break;
                case "3": libraryMenu(sc); break;
                case "4": hostelMenu(sc); break;
                case "0": exit=true; break;
                default: System.out.println("Invalid choice");
            }
        }
        System.out.println("Exiting. Goodbye!");
        sc.close();
    }

    private void studentMenu(Scanner sc){
        while(true){
            System.out.println("\n-- Student Management --");
            System.out.println("1. Add Student"); System.out.println("2. List Students"); System.out.println("3. Delete Student"); System.out.println("0. Back");
            System.out.print("Choose: "); String c=sc.nextLine().trim();
            try{
                if(c.equals("1")){
                    System.out.print("Name: "); String name=sc.nextLine();
                    System.out.print("Email: "); String email=sc.nextLine();
                    System.out.print("Course: "); String course=sc.nextLine();
                    int r = studentRepo.save(new Student(0,name,email,course));
                    System.out.println(r>0?"Saved":"Failed");
                } else if(c.equals("2")){
                    List<Student> list = studentRepo.findAll();
                    list.forEach(System.out::println);
                } else if(c.equals("3")){
                    System.out.print("Student ID to delete: "); int id=Integer.parseInt(sc.nextLine());
                    int r = studentRepo.deleteById(id);
                    System.out.println(r>0?"Deleted":"Not found");
                } else if(c.equals("0")) break;
                else System.out.println("Invalid");
            }catch(Exception e){ System.out.println("Error: "+e.getMessage()); }
        }
    }

    private void facultyMenu(Scanner sc){
        while(true){
            System.out.println("\n-- Faculty Management --");
            System.out.println("1. Add Faculty"); System.out.println("2. List Faculty"); System.out.println("3. Delete Faculty"); System.out.println("0. Back");
            System.out.print("Choose: "); String c=sc.nextLine().trim();
            try{
                if(c.equals("1")){
                    System.out.print("Name: "); String name=sc.nextLine();
                    System.out.print("Department: "); String dept=sc.nextLine();
                    System.out.print("Email: "); String email=sc.nextLine();
                    int r = facultyRepo.save(new Faculty(0,name,dept,email));
                    System.out.println(r>0?"Saved":"Failed");
                } else if(c.equals("2")){
                    facultyRepo.findAll().forEach(System.out::println);
                } else if(c.equals("3")){
                    System.out.print("Faculty ID to delete: "); int id=Integer.parseInt(sc.nextLine());
                    int r = facultyRepo.deleteById(id);
                    System.out.println(r>0?"Deleted":"Not found");
                } else if(c.equals("0")) break;
                else System.out.println("Invalid");
            }catch(Exception e){ System.out.println("Error: "+e.getMessage()); }
        }
    }

    private void libraryMenu(Scanner sc){
        while(true){
            System.out.println("\n-- Library Management --");
            System.out.println("1. Add Book"); System.out.println("2. List Books"); System.out.println("3. Delete Book"); System.out.println("4. Issue/Return Book"); System.out.println("0. Back");
            System.out.print("Choose: "); String c=sc.nextLine().trim();
            try{
                if(c.equals("1")){
                    System.out.print("Title: "); String title=sc.nextLine();
                    System.out.print("Author: "); String author=sc.nextLine();
                    int r = libraryRepo.save(new Book(0,title,author,false));
                    System.out.println(r>0?"Saved":"Failed");
                } else if(c.equals("2")){
                    libraryRepo.findAll().forEach(System.out::println);
                } else if(c.equals("3")){
                    System.out.print("Book ID to delete: "); int id=Integer.parseInt(sc.nextLine());
                    int r = libraryRepo.deleteById(id);
                    System.out.println(r>0?"Deleted":"Not found");
                } else if(c.equals("4")){
                    System.out.print("Book ID: "); int id=Integer.parseInt(sc.nextLine());
                    System.out.print("Issue? (y/n): "); String yn=sc.nextLine();
                    boolean issue = yn.equalsIgnoreCase("y");
                    int r = libraryRepo.setIssued(id, issue);
                    System.out.println(r>0?"Updated":"Not found");
                } else if(c.equals("0")) break;
                else System.out.println("Invalid");
            }catch(Exception e){ System.out.println("Error: "+e.getMessage()); }
        }
    }

    private void hostelMenu(Scanner sc){
        while(true){
            System.out.println("\n-- Hostel Management --");
            System.out.println("1. Add Room"); System.out.println("2. List Rooms"); System.out.println("3. Assign Room"); System.out.println("4. Vacate Room"); System.out.println("0. Back");
            System.out.print("Choose: "); String c=sc.nextLine().trim();
            try{
                if(c.equals("1")){
                    System.out.print("Room No: "); String roomNo=sc.nextLine();
                    int r = hostelRepo.save(new Room(0,roomNo,null));
                    System.out.println(r>0?"Saved":"Failed");
                } else if(c.equals("2")){
                    hostelRepo.findAll().forEach(System.out::println);
                } else if(c.equals("3")){
                    System.out.print("Room ID: "); int id=Integer.parseInt(sc.nextLine());
                    System.out.print("Occupant Name: "); String occ=sc.nextLine();
                    int r = hostelRepo.assignRoom(id, occ);
                    System.out.println(r>0?"Assigned":"Not found");
                } else if(c.equals("4")){
                    System.out.print("Room ID: "); int id=Integer.parseInt(sc.nextLine());
                    int r = hostelRepo.vacateRoom(id);
                    System.out.println(r>0?"Vacated":"Not found");
                } else if(c.equals("0")) break;
                else System.out.println("Invalid");
            }catch(Exception e){ System.out.println("Error: "+e.getMessage()); }
        }
    }
}
