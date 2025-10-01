USE campusmanagementdb;

INSERT INTO student(name, email, course) VALUES 
('Ashish Khatri', 'ashish@example.com', 'CSE'),
('Mehak', 'mehak0655@gmail.com', 'CSE');

INSERT INTO faculty(name, department, email) VALUES
('Dr. Mehta', 'Computer Science', 'mehta@campus.edu'),
('Dr. Sharma', 'Mathematics', 'sharma@campus.edu');

INSERT INTO book(title, author, issued) VALUES
('Introduction to Algorithms', 'Cormen', FALSE),
('Database Systems', 'Elmasri', FALSE);

INSERT INTO room(room_no, occupant) VALUES
('A-101', NULL),
('B-202', NULL);