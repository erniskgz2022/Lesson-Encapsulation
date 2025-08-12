package Lesson_Crud.task2;

import java.time.LocalDate;
import java.util.Arrays;

public class Customer {
    private long id;
    private String fullName;
    private String email;
    private LocalDate dateOfBirth;
    private  String phoneNumber;

    public Customer() {
    }

    public Customer(long id, String fullName, String email, LocalDate dateOfBirth, String phoneNumber) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.dateOfBirth = dateOfBirth;
        this.phoneNumber = phoneNumber;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }


    Customer [] customers = new Customer[10];
    int count = 0;

    public void createCustomer(Customer customer){
        customers[count++] = customer;
        System.out.println("Success");
    }

    public Customer[] getAllCustomers(){
        return customers;
    }

    public  Customer getByIdCustomer(long id){
        for (Customer customer : customers ){
            if (customer.getId() == id){
                return customer;
            }
        }
        return null;
    }

public void updateCustomerById(long id, Customer newCustomer){
        //Customer oldCustomer = getByIdCustomer(id);
        //oldCustomer.setFullName(newCustomer.getFullName());
        //oldCustomer.setEmail(newCustomer.getEmail());
        //System.out.println("Success!");
    //Variant2
    for (Customer customer : customers){
        if (customer.getId() == id){
            customer.setFullName(newCustomer.getFullName());
            customer.setEmail(newCustomer.getEmail());
            System.out.println("Soccess!");
            break;
        }else {
            System.out.println("Customer with ID " + id + " Not found");
        }
    }
}

    public void deleteCustomerById(long id) {
        int index = -1;

        // Элементти табуу
        for (int i = 0; i < count; i++) {
            if (customers[i] != null && customers[i].getId() == id) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("Customer with ID " + id + " not found");
            return;
        }

        // Жылдыруу
        for (int i = index; i < count - 1; i++) {
            customers[i] = customers[i + 1];
        }

        // Акыркы элементти null кылып, count азайтуу
        customers[count - 1] = null;
        count--;

        System.out.println("Deleted successfully!");
    }





    @Override
    public String toString() {
        return
                "\nId: " + id + "\n" +
                "FullName: " + fullName + "\n" +
                "Email: " + email + "\n" +
                "DateOfBirth: " + dateOfBirth + "\n" +
                "PhoneNumber: " + phoneNumber ;
    }
}
