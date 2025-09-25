import java.util.ArrayList;
import java.util.Scanner;
        
class User {
    String name, pass, phone;
    
    User(String name, String pass, String phone){
        this.name = name;
        this.pass = pass;
        this.phone = phone;
    }
}

public class Assigment3_OOP_ArrayList{
    static ArrayList<User> users = new ArrayList<>();
    
    public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       int choice;
       
       do {
            System.out.println("1. Input Data");
            System.out.println("2. Show Data");
            System.out.println("3. Delete Data");
            System.out.println("4. Exit");
            System.out.print("Your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 
            
            switch (choice) {
                case 1:
                    inputData(sc);
                    break;
                case 2:
                    showData();
                    break;
                case 3:
                    deleteData(sc);
                    break;
                case 4:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 4);

        sc.close();
    }
    
    static void inputData(Scanner sc) {
        System.out.print("Name : ");
        String name = sc.nextLine();
        System.out.print("Pass : ");
        String pass = sc.nextLine();
        System.out.print("Phone : ");
        String phone = sc.nextLine();
        users.add(new User(name, pass, phone));
        System.out.println("New data is added\n");
    }
    
    static void showData() {
        if (users.isEmpty()) {
            System.out.println("No data exists!\n");
            return;
        }
        System.out.printf("%-5s %-10s %-10s %-15s%n", "No", "Name", "Pass", "Phone");
        for (int i = 0; i < users.size(); i++) {
            User u = users.get(i);
            System.out.printf("%-5d %-10s %-10s %-15s%n", (i + 1), u.name, u.pass, u.phone);
        }
        System.out.println();
    }
    
    static void deleteData(Scanner sc) {
        if (users.isEmpty()) {
            System.out.println("No data exists!\n");
            return;
        }
        showData();
        System.out.print("Input data number to be deleted: ");
        int del = sc.nextInt();
        sc.nextLine();
        if (del < 1 || del > users.size()) {
            System.out.println("Invalid number!\n");
            return;
        }
        
        users.remove(del-1);
        System.out.println("Data is removed\n");
    }
}