package com.example.dzienniktreningowy;

public class Training {
    public int id;
    public String name;
    public String date;
    public String difficulty;
    public int duration;

    public Training(int id, String name, String date, String difficulty, int duration) {
        this.id = id;
        this.name = name;
        this.date = date;
        this.difficulty = difficulty;
        this.duration = duration;
    }
}
