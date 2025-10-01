package com.ashish.campus.model;

public class Room {
    private int id;
    private String roomNo;
    private String occupant; // student name or empty

    public Room() {}
    public Room(int id,String roomNo,String occupant){this.id=id;this.roomNo=roomNo;this.occupant=occupant;}
    public int getId(){return id;} public void setId(int id){this.id=id;}
    public String getRoomNo(){return roomNo;} public void setRoomNo(String roomNo){this.roomNo=roomNo;}
    public String getOccupant(){return occupant;} public void setOccupant(String occupant){this.occupant=occupant;}
    @Override public String toString(){
        return String.format("Room[id=%d, roomNo=%s, occupant=%s]", id, roomNo, occupant==null?"":occupant);
    }
}
