package com.example.Notes.controller;

import com.example.Notes.model.note;
import com.example.Notes.services.notesService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class notesController {

    private notesService notesService;

    public notesController(notesService notesService){
        this.notesService = notesService;
    }

    @PostMapping("/add")
    public note addNote(@RequestBody note note){
        return notesService.addnote(note);
    }

    @GetMapping("/all")
    public List<note> getAll(){
        return notesService.gellAllNotes();
    }

    @PutMapping("/update/{id}")
    public note update(@RequestBody note note,@PathVariable int id){
        return notesService.updatenote(id,note);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id){
        return notesService.deletenote(id);
    }
}
