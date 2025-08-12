package Lesson_Crud.HomeWork;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //TODO Бул экинчи вариянт дагы да логичный сканер менен консолдо  иштоо учун ынгайлуураак болот
        //TODO Обычный биз откон цикл жана условный операторлордун жардамы менен дагы да кодубузду женилдуу максатында колдондук

        Laptop laptop = new Laptop();
        while (true) {
            System.out.println("\n----- Laptop Management Menu -----");
            System.out.println("1 - Create Laptop");
            System.out.println("2 - Show All Laptops");
            System.out.println("3 - Get Laptop by ID");
            System.out.println("4 - Update Laptop by ID");
            System.out.println("5 - Delete Laptop by ID");
            System.out.println("0 - Exit");
            System.out.print("Choose an option: ");

            int choice = new Scanner(System.in).nextInt();
//            new Scanner(System.in).nextLine();  // clear buffer

            if (choice == 0) {
                System.out.println("Exiting program...");
                break;
            }

            switch (choice){
                case 1: //Create
                    Laptop newLaptop = new Laptop();
                    System.out.print("Write ID: ");
                    newLaptop.setId(new Scanner(System.in).nextLong());

                    System.out.print("Write down the brand: ");
                    newLaptop.setBrand(new Scanner(System.in).nextLine());

                    System.out.print("Write down the model: ");
                    newLaptop.setModel(new Scanner(System.in).nextLine());

                    System.out.print("Write down the memory: ");
                    newLaptop.setMemory(new Scanner(System.in).nextInt());

                    System.out.print("Write down the CPU: ");
                    newLaptop.setCpu(new Scanner(System.in).nextLine());

                    System.out.print("Write the year of release: ");
                    newLaptop.setYearOfRelease(new Scanner(System.in).nextInt());

                    laptop.createLaptop(newLaptop);
                    break;

                case 2: //Show All
                    Laptop [] laptops = laptop.getAllLaptops();
                    System.out.println("~~~~~~~ All Laptops ~~~~~~");
                    for (Laptop l : laptops) {
                        if (l != null){
                            System.out.println(l);
                            System.out.println("-------------------------");
                        }
                    }
                    System.out.print("Press Enter to return to menu....");
                    new Scanner(System.in).nextLine();
                    break;

                case 3: // Get by ID
                    System.out.print("Enter ID to find: ");
                    long idToFind = (new Scanner(System.in).nextLong());
                    Laptop found = laptop.getByIdLaptop(idToFind);
                    if (found != null){
                        System.out.println(found);
                        System.out.println("-----------------------------");
                    }else {
                        System.out.println("Laptop with ID " + idToFind + "Not found!!");
                    }
                    System.out.print("Press Enter to return to menu....");
                    new Scanner(System.in).nextLine();
                    break;

                case 4: // Update by ID
                    System.out.print("Enter ID to Update: ");
                    long idToUpdate = (new Scanner(System.in).nextLong());

                    Laptop updateLaptop = new Laptop();
                    System.out.print("Enter new Brand: ");
                    updateLaptop.setBrand(new Scanner(System.in).nextLine());
                    System.out.print("Enter new Model: ");
                    updateLaptop.setModel(new Scanner(System.in).nextLine());
                    System.out.print("Enter new Memory: ");
                    updateLaptop.setMemory(new Scanner(System.in).nextInt());
                    System.out.print("Enter new CPU: ");
                    updateLaptop.setCpu(new Scanner(System.in).nextLine());
                    System.out.print("Enter new Year of Release: ");
                    updateLaptop.setYearOfRelease(new Scanner(System.in).nextInt());
                    laptop.updateLaptopById(idToUpdate,updateLaptop);
                    break;

                case 5: // Delete
                    // TODO Негизи жавада делете кылыш более менее оной чем башкаларга караганда
                    System.out.print("Enter ID to Delete: ");
                    long idToDelete = new Scanner(System.in).nextLong();
                    laptop.deleteLaptopById(idToDelete);
                    break;
                default:
                    System.out.println("Invalid option, please try again..");
            }
        }
        new Scanner(System.in).close();



            //TODo Бул биринчи вариянт бул жакта консолдор менен иштеш бираз чаташып кетет экен
//            Laptop laptop1 = new Laptop();
//        laptop1.setId(1L);
//        System.out.println("~~~~~~~~~~Laptop-1~~~~~~~~~~");
//        System.out.print("Write down the brand: ");
//        laptop1.setBrand(new Scanner(System.in).nextLine());
//        System.out.print("Write down the model: ");
//        laptop1.setModel(new Scanner(System.in).nextLine());
//        System.out.print("Write down the memory: ");
//        laptop1.setMemory(new Scanner(System.in).nextInt());
//        System.out.print("Write down the CPU: ");
//        laptop1.setCpu(new Scanner(System.in).nextLine());
//        System.out.print("Write the year of release: ");
//        laptop1.setYearOfRelease(new Scanner(System.in).nextInt());
//
//        Laptop laptop2 = new Laptop();
//        laptop2.setId(2L);
//        System.out.println("~~~~~~~~~~Laptop-2~~~~~~~~~~");
//        System.out.print("Write down the brand: ");
//        laptop2.setBrand(new Scanner(System.in).nextLine());
//        System.out.print("Write down the model: ");
//        laptop2.setModel(new Scanner(System.in).nextLine());
//        System.out.print("Write down the memory: ");
//        laptop2.setMemory(new Scanner(System.in).nextInt());
//        System.out.print("Write down the CPU: ");
//        laptop2.setCpu(new Scanner(System.in).nextLine());
//        System.out.print("Write the year of release: ");
//        laptop2.setYearOfRelease(new Scanner(System.in).nextInt());
//
//        Laptop laptop3 = new Laptop();
//        laptop3.setId(3L);
//        System.out.println("~~~~~~~~~~Laptop-3~~~~~~~~~~");
//        System.out.print("Write down the brand: ");
//        laptop3.setBrand(new Scanner(System.in).nextLine());
//        System.out.print("Write down the model: ");
//        laptop3.setModel(new Scanner(System.in).nextLine());
//        System.out.print("Write down the memory: ");
//        laptop3.setMemory(new Scanner(System.in).nextInt());
//        System.out.print("Write down the CPU: ");
//        laptop3.setCpu(new Scanner(System.in).nextLine());
//        System.out.print("Write the year of release: ");
//        laptop3.setYearOfRelease(new Scanner(System.in).nextInt());
//
//        System.out.println("-----------Create----------");
//        laptop.createLaptop(laptop1);
//        laptop.createLaptop(laptop2);
//        laptop.createLaptop(laptop3);
//
//        System.out.println("~~~~~~~~~~~~~~GET ALL~~~~~~~~~~~~~");
//        System.out.println(Arrays.toString(laptop.getAllLaptops()));
//
//        System.out.println("-----------GET BY ID----------");
//        System.out.println(laptop.getByIdLaptop(2L));
//
//        System.out.println("~~~~~~~~~~UPDATE----------");
//        Laptop updateLaptop = new Laptop();
//        System.out.print("Write down the brand: ");
//        updateLaptop.setBrand(new Scanner(System.in).nextLine());
//        System.out.print("Write down the model: ");
//        updateLaptop.setModel(new Scanner(System.in).nextLine());
//        System.out.print("Write down the memory: ");
//        updateLaptop.setMemory(new Scanner(System.in).nextInt());
//        System.out.print("Write down the CPU: ");
//        updateLaptop.setCpu(new Scanner(System.in).nextLine());
//        System.out.print("Write the year of release: ");
//        updateLaptop.setYearOfRelease(new Scanner(System.in).nextInt());
//        laptop.updateLaptopById(2L,updateLaptop);
//
//        System.out.println("~~~~~~~~~~~~~~GET ALL~~~~~~~~~~~~~");
//        System.out.println(Arrays.toString(laptop.getAllLaptops()));
//
//        System.out.println("~~~~~~~~~~~~~~DELETE~~~~~~~~~~~~~~");
//        laptop.deleteLaptopById(2L);
//
//        System.out.println("~~~~~~~~~~~~~~GET ALL~~~~~~~~~~~~~");
//        System.out.println(Arrays.toString(laptop.getAllLaptops()));

    }
}
