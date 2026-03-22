package com.klu.university;

public class Student {

    private int id;
    private String name;
    private String course;
    private int year;

    public Student(int id, String name, String course, int year) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.year = year;
    }

    public int getId()       { return id; }
    public String getName()  { return name; }
    public String getCourse(){ return course; }
    public int getYear()     { return year; }

    public void setId(int id)          { this.id = id; }
    public void setName(String name)   { this.name = name; }
    public void setCourse(String c)    { this.course = c; }
    public void setYear(int year)      { this.year = year; }
}
