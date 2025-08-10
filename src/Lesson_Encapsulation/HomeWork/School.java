package Lesson_Encapsulation.HomeWork;

public class School {
    private String name;
    private String city;
    private int numberOfTeachers;
    private boolean hasLibrary;

    public String getName () {
        return name;
    }

    public String getCity () {
        return city;
    }

    public int getNumberOfTeachers () {
        return numberOfTeachers;
    }

    public boolean gethasLibrery () {
        return hasLibrary;
    }
    public void setName (String name){
        this.name = name;
    }
    public void setCity (String city){
        this.city = city;
    }
    public void setNumberOfTeachers (int numberOfTeachers) {
        this.numberOfTeachers = numberOfTeachers;
    }
    public void setHasLibrary (boolean hasLibrary){
        this.hasLibrary = hasLibrary;
    }

    public void getInfo2(){
        System.out.print("---------Schools----------");
        System.out.println("\nName: " + name + "\n" +
                "City: " + city + "\n" +
                "Numbers of Teachers: " + numberOfTeachers + "\n" +
                "Has Library: " + hasLibrary);
    }

}
