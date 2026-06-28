package com.example.Notes;

import com.example.Notes.model.note;
import org.springframework.data.jpa.repository.JpaRepository;

public interface noterepository extends JpaRepository<note, Integer> {

}
