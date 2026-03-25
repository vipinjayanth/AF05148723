package main;

import dao.HabitDAO;
import model.Habit;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HabitDAO dao = new HabitDAO();

        while (true) {
            System.out.println("\n--- Habit Tracker ---");
            System.out.println("1. Add Habit");
            System.out.println("2. View Habits");
            System.out.println("3. Update Status");
            System.out.println("4. Delete Habit");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Habit name: ");
                    String name = sc.next();

                    System.out.print("Status (Done/Not Done): ");
                    String status = sc.next();

                    System.out.print("Date (YYYY-MM-DD): ");
                    String date = sc.next();

                    dao.addHabit(new Habit(name, status, date));
                    break;

                case 2:
                    dao.viewHabits();
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    System.out.print("New Status: ");
                    String newStatus = sc.next();

                    dao.updateStatus(id, newStatus);
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    int delId = sc.nextInt();

                    dao.deleteHabit(delId);
                    break;

                case 5:
                    sc.close();
                    System.out.println("Exiting...");
                    System.exit(0);
            }
        }
    }
}