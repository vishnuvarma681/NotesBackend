package com.example.Notes.model;

public class note {

    private int id;
    private  String title;
    private  String content;

    public int getid(){
        return id;
    }

    public void setid(int id){
        this.id = id;
    }

    public String gettitle(){
        return title;
    }

    public void settitle(String title){
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setcontent(String content){
        this.content = content;
    }

}
