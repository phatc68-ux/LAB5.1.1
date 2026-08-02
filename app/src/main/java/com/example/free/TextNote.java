package com.example.free;

public class TextNote extends Note {

    private String content;

    public void setContent(String content){
        this.content = content;
    }

    public String getContent(){
        return content;
    }

    @Override
    public String getSummary(){

        return "Title : " + getTitle() + "\nDate : " + getCreatedDate() + "\nContent : " + content;
    }

    public void setTextContent(){

    }

}