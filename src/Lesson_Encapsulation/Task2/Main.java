package Lesson_Encapsulation.Task2;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
            Student s = new Student();

        System.out.print("Write name: " );
        s.setName(new Scanner(System.in).nextLine());
        System.out.print("Write Surname: ");
        s.setSurName(new Scanner(System.in).nextLine());
        System.out.print("Write Age: ");
        s.setAge(new Scanner(System.in).nextInt());
        System.out.println("----Add Courses---- ");
        System.out.print("Courses 1: ");
        String courses1 = new Scanner(System.in).nextLine();
        System.out.print("Courses 2: ");
        String courses2 = new Scanner(System.in).nextLine();

        String [] courses = {courses1,courses2};
        s.setCourses(courses);

        System.out.println("Name: " + s.getName());
        System.out.println("Surname: " + s.getSurName());
        System.out.println("Age: " + s.getAge());
        System.out.println("Courses: " + Arrays.toString(s.getCourses()));
    }
}
