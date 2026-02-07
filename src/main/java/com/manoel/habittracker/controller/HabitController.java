package com.manoel.habittracker.controller;


import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.manoel.habittracker.model.Habit;
import com.manoel.habittracker.service.HabitService;
import org.springframework.web.bind.annotation.PostMapping;


@RestController
@RequestMapping("/habits")
public class HabitController {
    private final HabitService service;

    public HabitController(HabitService service){
        this.service = service;
    }
    @PostMapping
    public Habit create(@RequestBody Habit habit){
        return service.save(habit);
    }
    
}
