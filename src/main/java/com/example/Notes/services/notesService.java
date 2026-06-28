package com.example.Notes.services;

import com.example.Notes.model.note;
import com.example.Notes.noterepository;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class notesService {

     private note note;

     private noterepository noterepository;

     public notesService(noterepository noterepository){
         this.noterepository = noterepository;
     }

    public note addnote(note note){
        return noterepository.save(note);
    }

    public List<note> gellAllNotes(){
        return noterepository.findAll();
    }

    public note getnote(int id){
        return noterepository.findById(id).orElse(null);
    }

    public note updatenote(int id,note newnote){
        note = noterepository.findById(id).orElse(null);

        if(note == null){
            return null;
        }
        note.setTitle(newnote.getTitle());
        note.setContent(newnote.getContent());

        return noterepository.save(note);
    }

    public String deletenote(int id){
        if(noterepository.existsById(id)){
            noterepository.deleteById(id);
            return "Note deleted Successfully";
        }else{
            return "Note not found";
        }
    }

}
