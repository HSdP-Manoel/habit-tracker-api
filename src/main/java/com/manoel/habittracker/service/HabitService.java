package com.manoel.habittracker.service;

import org.springframework.stereotype.Service;

import com.manoel.habittracker.model.Habit;
import com.manoel.habittracker.repository.HabitRepository;

@Service
public class HabitService {
    private final HabitRepository repository;
    public HabitService(HabitRepository repository){
        this.repository = repository;
    }
     public Habit save(Habit habit){
        return repository.save(habit);
     }
}
