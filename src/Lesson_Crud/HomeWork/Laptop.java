package Lesson_Crud.HomeWork;

import java.time.LocalDate;
import java.util.Arrays;

public class Laptop {
    private long id;
    private String brand;
    private String model;
    private int memory;
    private  String cpu;
    private int yearOfRelease;

    public Laptop() {
    }

    public Laptop(long id, String brand, String model, int memory, String cpu, int yearOfRelease) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.memory = memory;
        this.cpu = cpu;
        this.yearOfRelease = yearOfRelease;
    }

    public long getId(){
        return id;
    }

    public String getBrand(){
        return brand;
    }

    public String getModel(){
        return model;
    }

    public int getMemory(){
        return memory;
    }

    public String getCpu(){
        return cpu;
    }

    public int getYearOfRelease(){
        return yearOfRelease;
    }

    public void setId(long id){
        this.id = id;
    }

    public void setModel(String model){
        this.model = model;
    }

    public void setBrand(String brand){
        this.brand = brand;
    }

    public void setMemory(int memory){
        this.memory = memory;
    }

    public void setCpu(String cpu){
        this.cpu = cpu;
    }

    public void setYearOfRelease(int yearOfRelease){
        this.yearOfRelease = yearOfRelease;
    }

    //todo Create
    Laptop[] laptops = new Laptop[5];
    int count = 0;
    public void createLaptop(Laptop laptop){
        laptops[count++] = laptop;
        System.out.println("Successfully created!!!");
    }

    //todo Read-Alllaptop

    public Laptop [] getAllLaptops(){

        return laptops;

    }

    //todo GetByIdLaptop

    public Laptop  getByIdLaptop(long id){
        for (Laptop laptop : laptops) {
            if (laptop.getId() == id){
                return laptop;
            }
        }
        return null;
    }


    public void updateLaptopById(long id, Laptop newLaptop){
        Laptop oldLaptop = getByIdLaptop(id);
        oldLaptop.setBrand(newLaptop.getBrand());
        oldLaptop.setModel(newLaptop.getModel());
        oldLaptop.setMemory(newLaptop.getMemory());
        oldLaptop.setCpu(newLaptop.getCpu());
        oldLaptop.setYearOfRelease(newLaptop.getYearOfRelease());
        System.out.println("Update successful!!!");


    }

    public void deleteLaptopById(long id){
        int index = -1;

        for (int i = 0; i < count; i++) {
            if (laptops[i] != null && laptops[i].getId() == id){
                index = i;
                break;
            }
        }

        if (index == -1){
            System.out.println("Laptop with ID" + id + "Not found");
            return;
        }

        for (int i = index; i < count; i++) {
            laptops[i] = laptops[i + 1];
        }

        laptops[count - 1] = null;
        count--;

        System.out.println("Deleted successfully!!");

    }


    @Override
    public String toString() {
        return
                "\nID: " + id + "\n" +
                "Brand: " + brand + '\n' +
                "Model: " + model + '\n' +
                "Memory: " + memory + "\n" +
                "CPU: " + cpu + '\n' +
                "Year Of Release: " + yearOfRelease ;
    }

    }


