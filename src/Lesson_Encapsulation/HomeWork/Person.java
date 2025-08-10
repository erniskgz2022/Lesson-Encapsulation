package Lesson_Encapsulation.HomeWork;

public class Person {
    private String name;
    private int age;
    private String profession;
    private Car car; // Personдин унаасы болушу мүмкүн

    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public String getProfession(){
        return profession;
    }
    public Car getCar(){
        return car;
    }

    public void setName (String name){
        this.name = name;
    }

    public void setAge (int age){
        this.age = age;
    }

    public void setProfession (String profession){
        this.profession = profession;
    }

    public void setCar (Car car){
            this.car = car;
    }

    public void getInfo4(){
        System.out.print("---------Persons----------");
        System.out.println("\nName: " + name + "\n" +
                "Age: " + age + "\n" +
                "Profession: " + profession );
        if (car != null) {
            System.out.println("Car Brand: " + car.getBrand() + "," +
                    " Car Model: " + car.getModel() + "," + " Car Year: " + car.getYear()+ "," +
                    " Car Engine Volume: " + car.getEngineVolume());
        } else {
            System.out.println("Car: No car assigned");
        }

    }

}
