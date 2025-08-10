package Lesson_Encapsulation.Task2;

public class Student {
    private String name;
    private  String surName;
    private int age;
    private  String [] courses;

    public String getName (){
        return name;
    }
    public String getSurName (){
        return surName;
    }
    public int getAge (){
        return age;
    }
    public String [] getCourses (){
        return courses;
    }

    public void setName (String name) {
        this.name = name;
    }

    public void setSurName (String surName) {
        this.surName = surName;
    }
    public void setAge (int age) {
        this.age = age;
    }
    public void setCourses (String [] courses) {
        this.courses = courses;
    }


}
