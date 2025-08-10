package Lesson_Encapsulation.HomeWork;

public class University {
    private String name;
    private String location;
    private int foundedYear;
    private int numberOfStudents;

    public String getName (){
        return name;
    }
    public  String getLocation() {
        return  location;
    }

    public int getFoundedYear (){
        return foundedYear;
    }

    public int getNumberOfStudents () {
        return numberOfStudents;
    }

    public void setName (String name) {
        this.name = name;
    }

    public  void  setLocation (String location) {
        this.location = location;
    }

    public void setFoundedYear (int foundedYear) {
        this.foundedYear = foundedYear;
    }

    public  void setNumberOfStudents (int numberOfStudents){
        this.numberOfStudents = numberOfStudents;
    }

    public void getInfo(){
        System.out.print("---------Universities----------");
        System.out.println("\nName: " + name + "\n" +
                "Location: " + location + "\n" +
                "Founded Year: " + foundedYear + "\n" +
                "Numbers of Students: " + numberOfStudents);
    }
}
