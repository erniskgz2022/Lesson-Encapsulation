package Lesson_Encapsulation.HomeWork;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        University university1 = new University ();
        university1.setName("Kyrgyz-Turkish Manas University");
        university1.setLocation("Bishkek");
        university1.setFoundedYear(1995);
        university1.setNumberOfStudents(12000);
        University university2 = new University();
        university2.setName("Istanbul international University");
        university2.setLocation("Istanbul");
        university2.setFoundedYear(1992);
        university2.setNumberOfStudents(80000);
        University university3 = new University();
        university3.setName("Kyrgyz National University");
        university3.setLocation("Bishkek");
        university3.setFoundedYear(1925);
        university3.setNumberOfStudents(26000);
        University university4 = new University();
        university4.setName("КГМА Университет");
        university4.setLocation("Bishkek");
        university4.setFoundedYear(1995);
        university4.setNumberOfStudents(15000);
        School school1 = new School();
        school1.setName("№5 мектеп");
        school1.setCity("Бишкек");
        school1.setNumberOfTeachers(45);
        school1.setHasLibrary(true);
        School school2 = new School();
        school2.setName("№17 мектеп");
        school2.setCity("Ош");
        school2.setNumberOfTeachers(30);
        school2.setHasLibrary(false);
        School school3 = new School();
        school3.setName("№10 Мектеп");
        school3.setCity("Каракол");
        school3.setNumberOfTeachers(25);
        school3.setHasLibrary(true);
        School school4 = new School();
        school4.setName("№23 гимназия");
        school4.setCity("Талас");
        school4.setNumberOfTeachers(40);
        school4.setHasLibrary(false);
        Car car1 = new Car();
        car1.setBrand("Toyota");
        car1.setModel("Camry");
        car1.setYear(2022);
        car1.setEngineVolume(2.5);
        Car car2 = new Car();
        car2.setBrand("Tesla");
        car2.setModel("Model S");
        car2.setYear(2023);
        car2.setEngineVolume(0.0);
        Car car3 = new Car();
        car3.setBrand("BMW");
        car3.setModel("X5");
        car3.setYear(2021);
        car3.setEngineVolume(3.0);
        Person person1 = new Person();
        person1.setName("Ali");
        person1.setAge(25);
        person1.setProfession("Юрист");
        person1.setCar(car1);
        Person person2 = new Person();
        person2.setName("Leyla");
        person2.setAge(30);
        person2.setProfession("Доктор");
        person2.setCar(car2);
        Person person3 = new Person();
        person3.setName("Murat");
        person3.setAge(35);
        person3.setProfession("Инженер");

        University[] universities = {university1,university2,university3,university4};
        School[] schools = {school1,school2,school3,school4};
        Car [] cars = {car1,car2,car3};
        Person[] people = {person1,person2,person3};

        for (University university : universities) {
            university.getInfo();
        }

        for (School school : schools) {
            school.getInfo2();
        }

        for (Car car : cars) {
            car.getInfo3();
        }

        for (Person person : people) {
            person.getInfo4();
        }


    }
}
