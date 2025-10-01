package com.ashish.campus.repository;

import com.ashish.campus.model.Student;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class StudentRepository {
    private final JdbcTemplate jdbc;
    private final RowMapper<Student> mapper = (rs, rowNum) ->
            new Student(rs.getInt("id"), rs.getString("name"), rs.getString("email"), rs.getString("course"));

    public StudentRepository(JdbcTemplate jdbc){this.jdbc=jdbc;}

    public int save(Student s){
        return jdbc.update("INSERT INTO student(name,email,course) VALUES(?,?,?)",
                s.getName(), s.getEmail(), s.getCourse());
    }
    public List<Student> findAll(){ return jdbc.query("SELECT * FROM student", mapper); }
    public int deleteById(int id){ return jdbc.update("DELETE FROM student WHERE id=?", id); }

    public int count(){ return jdbc.queryForObject("SELECT COUNT(*) FROM student", Integer.class); }
}
