package com.ashish.campus.repository;

import com.ashish.campus.model.Book;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class LibraryRepository {
    private final JdbcTemplate jdbc;
    private final RowMapper<Book> mapper = (rs, rowNum) ->
            new Book(rs.getInt("id"), rs.getString("title"), rs.getString("author"), rs.getBoolean("issued"));

    public LibraryRepository(JdbcTemplate jdbc){this.jdbc=jdbc;}

    public int save(Book b){
        return jdbc.update("INSERT INTO book(title,author,issued) VALUES(?,?,?)",
                b.getTitle(), b.getAuthor(), b.isIssued());
    }
    public List<Book> findAll(){ return jdbc.query("SELECT * FROM book", mapper); }
    public int deleteById(int id){ return jdbc.update("DELETE FROM book WHERE id=?", id); }
    public int setIssued(int id, boolean issued){ return jdbc.update("UPDATE book SET issued=? WHERE id=?", issued, id); }

    public int count(){ return jdbc.queryForObject("SELECT COUNT(*) FROM book", Integer.class); }
    public int countIssued(){ return jdbc.queryForObject("SELECT COUNT(*) FROM book WHERE issued=true", Integer.class); }
}
