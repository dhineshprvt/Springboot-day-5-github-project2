package com.day5;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BugDAO dao = new BugDAO();

        while (true) {

            System.out.println();

            System.out.println(
                    "===== Mini Issue Tracker ====="
            );

            System.out.println("1. Add Bug");
            System.out.println("2. View All Bugs");
            System.out.println("3. Update Bug Status");
            System.out.println("4. Delete Bug");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Description: ");
                    String description = sc.nextLine();

                    System.out.print("Enter Status: ");
                    String status = sc.nextLine();

                    Bug bug =
                            new Bug(title, description, status);

                    dao.addBug(bug);

                    break;

                case 2:

                    dao.viewBugs();

                    break;

                case 3:

                    System.out.print("Enter Bug ID: ");

                    int updateId = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter New Status: ");

                    String newStatus = sc.nextLine();

                    dao.updateBugStatus(updateId, newStatus);

                    break;

                case 4:

                    System.out.print("Enter Bug ID: ");

                    int deleteId = sc.nextInt();

                    dao.deleteBug(deleteId);

                    break;

                case 5:

                    System.out.println("Application Closed");

                    sc.close();

                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}