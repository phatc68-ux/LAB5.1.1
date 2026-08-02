package com.example.free;

public class UserNote {

    private User user;
    private Note note;

    public void setUser(User user){
        this.user = user;
    }

    public void setNote(Note note){
        this.note = note;
    }

    public String showNote(){

        return "User : " + user.getUsername() + "\n" + note.getSummary();
    }

}