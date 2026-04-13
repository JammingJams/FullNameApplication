package com.pluralsight;

import java.util.Scanner;

import java.util.InputMismatchException;

public class FullNameApplication {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Please enter your first name!");
        String firstName = sc.nextLine().trim();
        System.out.println("Please enter your middle name (optional)!");
        String middleName = sc.nextLine();
        System.out.println("Please enter your last name!");
        String lastName = sc.nextLine().trim();
        System.out.println("Please enter your suffix (optional)!");
        String suffix = sc.nextLine();

        if (firstName.trim().isEmpty()) {
            throw new InputMismatchException("No input provided");
        }

        //if (middleName.trim().isEmpty()) {
        //    throw new InputMismatchException("No input provided");
        //}

        if (lastName.trim().isEmpty()) {
            throw new InputMismatchException("No input provided");
        }

        //if (suffix.trim().isEmpty()) {
        //    throw new InputMismatchException("No input provided");
        //}

        if (middleName.equals(" ")) {
            String fullName = firstName.substring(0, 1).toUpperCase() + firstName.substring(1).toLowerCase() + " "
             + lastName.substring(0, 1).toUpperCase() + lastName.substring(1).toLowerCase() + " " + suffix.trim();
            System.out.println(fullName);
        }
        else {
            String fullName = firstName.substring(0, 1).toUpperCase() + firstName.substring(1).toLowerCase() + " " + middleName.substring(0, 1).toUpperCase().trim()
                    + middleName.substring(1).trim() + " " + lastName.substring(0, 1).toUpperCase() + lastName.substring(1).toLowerCase() + " " + suffix.trim();
            System.out.println(fullName);
        }





    }
}
