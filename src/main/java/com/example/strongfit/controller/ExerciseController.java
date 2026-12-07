package com.example.strongfit.controller;


import com.example.strongfit.dto.ExerciseProgressDTO;
import com.example.strongfit.model.Exercise;
import com.example.strongfit.repository.ExerciseRepository;
import com.example.strongfit.service.ProgressService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

//Ii spune lui spring boot ca aceasta clasa primeste cereri web si la transforma ce retunreaza in json
@RestController
//stabileste adresa de baza pentru toata clasa. Orice metoda din clasa va raspunde la url-ul ("/api/exercises")
@RequestMapping("/api/exercices")

public class ExerciseController {

    private final ExerciseRepository repository;
    private final ProgressService progressService;

    public ExerciseController(ExerciseRepository repository, ProgressService progressService){
        this.repository = repository;
        this.progressService = progressService;
    }

    //leaga metoda getAllExercices() de comanda http get (comanda pe care o trimitr beowserul cand intri pe un link)
    @GetMapping
    public List<Exercise> getAllExercises(){
        return repository.findAll();
    }

    @GetMapping("/{id}/progress")
    public ExerciseProgressDTO getExerciseProgress(@PathVariable Long id){
        return progressService.calculateProgress(id);
    }

    @PostMapping
    public Exercise addExercise(@Valid @RequestBody Exercise newExercise){
        newExercise.setId(null);
        return repository.save(newExercise);
    }

    @PutMapping("/{id}")
    public Exercise updateExercise(@Valid @PathVariable Long id, @RequestBody Exercise updatedData){
       return repository.findById(id)
               .map(existing -> {
                   existing.setName(updatedData.getName());
                   existing.setMuscleGroup(updatedData.getMuscleGroup());
                   return repository.save(existing);
               })
               .orElse(null);
    }

    @DeleteMapping("/{id}")
    public String deleteString(@PathVariable Long id){
       if(repository.existsById(id)){
           repository.deleteById(id);
           return "Exercitiul cu ID " + id + " a fost sters din baza de date.";
       }
        else
            return "Nu a fost gasit nici un exercitiu cu ID " + id;
    }
}
