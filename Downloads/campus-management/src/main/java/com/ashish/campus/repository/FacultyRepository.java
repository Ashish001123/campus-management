package com.ashish.campus.repository;

import com.ashish.campus.model.Faculty;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class FacultyRepository {
    private final JdbcTemplate jdbc;
    private final RowMapper<Faculty> mapper = (rs, rowNum) ->
            new Faculty(rs.getInt("id"), rs.getString("name"), rs.getString("department"), rs.getString("email"));

    public FacultyRepository(JdbcTemplate jdbc){this.jdbc=jdbc;}

    public int save(Faculty f){
        return jdbc.update("INSERT INTO faculty(name,department,email) VALUES(?,?,?)",
                f.getName(), f.getDepartment(), f.getEmail());
    }
    public List<Faculty> findAll(){ return jdbc.query("SELECT * FROM faculty", mapper); }
    public int deleteById(int id){ return jdbc.update("DELETE FROM faculty WHERE id=?", id); }

    public int count(){ return jdbc.queryForObject("SELECT COUNT(*) FROM faculty", Integer.class); }
}
