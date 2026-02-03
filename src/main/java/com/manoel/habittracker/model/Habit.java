package com.manoel.habittracker.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "habits")
public class Habit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Id;
    private String name;
    private boolean done;

    public Habit(){

    }
    public Habit(String name, boolean done){
        this.name = name;
        this.done = done;
    }

    public long getId() {
        return Id;
    }

    public String getName() {
        return name;
    }

    public boolean isDone(){
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }
    public void setName(String name) {
        this.name = name;
    }

}
