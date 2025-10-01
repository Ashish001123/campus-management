package com.ashish.campus.repository;

import com.ashish.campus.model.Room;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class HostelRepository {
    private final JdbcTemplate jdbc;
    private final RowMapper<Room> mapper = (rs, rowNum) ->
            new Room(rs.getInt("id"), rs.getString("room_no"), rs.getString("occupant"));

    public HostelRepository(JdbcTemplate jdbc){this.jdbc=jdbc;}

    public int save(Room r){
        return jdbc.update("INSERT INTO room(room_no,occupant) VALUES(?,?)",
                r.getRoomNo(), r.getOccupant());
    }
    public List<Room> findAll(){ return jdbc.query("SELECT * FROM room", mapper); }
    public int assignRoom(int id, String occupant){ return jdbc.update("UPDATE room SET occupant=? WHERE id=?", occupant, id); }
    public int vacateRoom(int id){ return jdbc.update("UPDATE room SET occupant=NULL WHERE id=?", id); }
    public int deleteById(int id){ return jdbc.update("DELETE FROM room WHERE id=?", id); }

    public int count(){ return jdbc.queryForObject("SELECT COUNT(*) FROM room", Integer.class); }
    public int countOccupied(){ return jdbc.queryForObject("SELECT COUNT(*) FROM room WHERE occupant IS NOT NULL", Integer.class); }
}
