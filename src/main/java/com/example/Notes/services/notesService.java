package com.example.Notes.services;

import com.example.Notes.model.note;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class notesService {

     private note note;

    ArrayList<note> notes = new ArrayList<>();
    int idcount = 1;

    public note addnote(note note){
        note.setid(idcount);
        idcount++;
        notes.add(note);
        return note;
    }

    public List<note> gellAllNotes(){
        return notes;
    }

    public note getnote(int id){
        for(note note : notes){
            if(note.getid() == id){
                return note;
            }
        }
        return null;
    }

    public note updatenote(int id,note newnote){
        for(note note : notes){
            if(newnote.getid() == id){
                newnote.setcontent(newnote.getContent());
                newnote.settitle(newnote.gettitle());
                return note;
            }
        }
        return null;
    }

    public String deletenote(int id){
        for(note note : notes){
            if(note.getid() == id){
                notes.remove(note);
                return "Note removed successfully";
            }
        }
        return "Note not found";
    }

}
