package Lesson_Crud.task1;

public class Main {
    public static void main(String[] args) {
        House house = new House("10 mkr", 4,100.3);
        System.out.println(house + "\nTotal price: " + house.calculatePrice(1200));
    }


}
