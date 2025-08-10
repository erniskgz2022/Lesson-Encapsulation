package Lesson_Encapsulation.HomeWork;

public class Car {
    private String brand;
    private String model;
    private int year;
    private double engineVolume;

    public String getBrand(){
        return brand;
    }

    public String getModel(){
        return model;
    }

    public int getYear(){
        return year;
    }

    public double getEngineVolume(){
        return engineVolume;
    }

    public void setBrand (String brand){
        this.brand = brand;
    }

    public void setModel (String model){
        this.model = model;
    }

    public void setYear (int year){
        this.year = year;
    }

    public void setEngineVolume (double engineVolume){
        this.engineVolume = engineVolume;
    }

    public void getInfo3(){
        System.out.print("---------Cars----------");
        System.out.println("\nBrand: " + brand + "\n" +
                "Model: " + model + "\n" +
                "Year: " + year + "\n" +
                "Engine Volume: " + engineVolume);
    }

}
