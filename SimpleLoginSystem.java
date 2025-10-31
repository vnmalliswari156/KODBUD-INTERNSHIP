import java.util.HashMap;
import java.util.Scanner;

public class SimpleLoginSystem {
    public static void main(String[] args) {
        // Dummy credentials stored in a HashMap
        HashMap<String, String> users = new HashMap<>();
        users.put("Malliswari", "Malli123");
        users.put("Varun", "Varun123");
        users.put("Prashanthu", "prashu123");
        users.put("Sree", "Sree123");

        Scanner sc = new Scanner(System.in);

        System.out.println("=====  Login System =====");
        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        // Validate login
        if (users.containsKey(username)) {
            if (users.get(username).equals(password)) {
                System.out.println("Login Successful! Welcome, " + username);
            } else {
                System.out.println(" Incorrect Password!");
            }
        } else {
            System.out.println(" Username not found!");
        }

        sc.close();
    }
}