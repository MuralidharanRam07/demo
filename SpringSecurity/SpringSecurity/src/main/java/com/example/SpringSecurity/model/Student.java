package com.example.SpringSecurity.model;

public class Student {
    private int rno;
    private String Name;
    private String Tech;

    public int getRno() {
        return rno;
    }

    public void setRno(int rno) {
        this.rno = rno;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getTech() {
        return Tech;
    }

    public void setTech(String tech) {
        Tech = tech;
    }

    public Student(int rno, String name, String tech) {
        this.rno = rno;
        Name = name;
        Tech = tech;
    }
}
