Campus Management System (Terminal) - Java Spring Boot (JDBC)
===========================================================

What this is
- A terminal-based campus management system using Spring Boot and JDBC (H2 database).
- Supports Student, Faculty, Library (books), and Hostel (rooms) management from a console menu.

How to run
1. Requirements: Java 17+, Maven.
2. Build:
   mvn clean package
3. Run:
   java -jar target/campus-management-1.0.0.jar
   or
   mvn spring-boot:run

Notes
- H2 database file will be created at ~/campusdb (H2 default location).
- You can open the H2 console at runtime (if needed) at http://localhost:8080/h2-console and connect with JDBC URL: jdbc:h2:~/campusdb user: sa password: <empty>

Authors
- Generated for Ashish by ChatGPT.

